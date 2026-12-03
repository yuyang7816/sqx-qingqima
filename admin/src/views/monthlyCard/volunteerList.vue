<template>
	<div class="volunteer-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">报名志愿</span>
			<h1 class="volunteer-list-page__title">志愿者申请列表</h1>
			<p class="volunteer-list-page__desc">查看与管理志愿者申请记录，支持按状态、姓名与电话筛选</p>
		</div>

		<div class="nf-filter-card">
			<div class="volunteer-list-page__filter-header">筛选条件</div>
			<div class="volunteer-list-page__filter-body">
				<div class="volunteer-list-page__filter-item">
					<span class="volunteer-list-page__filter-label">状态</span>
					<el-select
						class="volunteer-list-page__filter-select"
						v-model="statusT"
						placeholder="请选择状态"
						@change="magNotice()"
					>
						<el-option
							v-for="item in states1"
							:key="item.value"
							:label="item.label"
							:value="item.value"
						></el-option>
					</el-select>
				</div>
				<div class="volunteer-list-page__filter-item">
					<span class="volunteer-list-page__filter-label">真实姓名</span>
					<el-input
						class="volunteer-list-page__filter-input"
						@keydown.enter.native="magNotice"
						clearable
						placeholder="请输入真实姓名"
						v-model="userNameT"
					></el-input>
				</div>
				<div class="volunteer-list-page__filter-item">
					<span class="volunteer-list-page__filter-label">联系电话</span>
					<el-input
						class="volunteer-list-page__filter-input"
						@keydown.enter.native="magNotice"
						clearable
						placeholder="请输入联系电话"
						v-model="phoneT"
					></el-input>
				</div>
				<div class="volunteer-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="magNotice">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="magNoticeDx">重置</el-button>
				</div>
			</div>
		</div>

		<div class="volunteer-list-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="志愿者申请列表" name="first">
					<div class="nf-table-card volunteer-list-page__table-card">
						<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
							<el-table-column prop="applyId" label="编号" width="80">
							</el-table-column>
							<el-table-column prop="userName" label="真实姓名">
							</el-table-column>
							<el-table-column prop="phone" label="联系电话">
							</el-table-column>
							<el-table-column prop="age" label="年龄">
							</el-table-column>
							<el-table-column prop="sex" label="性别">
								<template slot-scope="scope">
									<div v-if="scope.row.sex==1">男</div>
									<div v-else>女</div>
								</template>
							</el-table-column>
							<el-table-column prop="createTime" label="创建时间">
							</el-table-column>
							<el-table-column prop="status" label="状态" width="100" fixed="right">
								<template slot-scope="scope">
									<div v-if="scope.row.status==0">未读</div>
									<div v-if="scope.row.status==1">已读</div>
									<el-switch v-model="scope.row.status" @change="change(scope.row)" v-if="scope.row.status==0"
										:disabled="!isAuth('materialsList:update')" :active-value="1"
										:inactive-value="0" active-color="#13ce66" inactive-color="#ff4949">
									</el-switch>
								</template>
							</el-table-column>
						</el-table>
						<div class="volunteer-list-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[5, 10, 20, 50, 100]" :page-size="limit" :current-page="page"
								layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>
			</el-tabs>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				state: 3,
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				shopNameT:'',
				phoneT:'',
				userNameT:'',
				statusT: '',
				states1: [{
						label: '全部',
						value: ''
					},
				
				{
					label: '已读',
					value: 1
				},
				{
					label: '未读',
					value: 0
				},
				],

			}
		},
		methods: {
			// 详情跳转
			updataDetails(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				});
			},
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleClick(tab, event) {
				if (tab._props.label == '报名申请列表') {
					this.page = 1
					this.limit = 10
					this.state = 1
					this.dataSelect()
				}
				if (tab._props.label == '捐助者申请列表') {
					this.page = 1
					this.limit = 10
					this.state = 2
					this.dataSelect()
				}
				if (tab._props.label == '志愿者申请列表') {
					
					this.limit = 10
					this.state = 3
					this.dataSelect()
				}
			},
			// 刷新
			magNotice() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			magNoticeDx() {
				this.shopNameT = ''
				this.phoneT = ''
				this.userNameT = ''
				this.page = 1
				this.statusT = ''
				this.dataSelect()
			},
			
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('apply/selectApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'classify': this.state,
						'userName': this.userNameT,
						'phone':this.phoneT,
						'shopName':this.shopNameT,
						'status':this.statusT
						
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					
					let returnData = data.data;
					this.tableData = returnData

				})
			},
			// 是否已读
			change(row) {
				this.$http({
					url: this.$http.adornUrl('apply/updateApply'),
					method: 'post',
					data: this.$http.adornData(row)
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}else{
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
					
				})
			},
			
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.volunteer-list-page {
	overflow-x: hidden;
}

.volunteer-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.volunteer-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.volunteer-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.volunteer-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.volunteer-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.volunteer-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.volunteer-list-page__filter-input {
	width: 200px;
}

.volunteer-list-page__filter-select {
	width: 150px;
}

.volunteer-list-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.volunteer-list-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.volunteer-list-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.volunteer-list-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.volunteer-list-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.volunteer-list-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.volunteer-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.volunteer-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.volunteer-list-page >>> .el-table td,
.volunteer-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.volunteer-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.volunteer-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.volunteer-list-page >>> .el-input__inner:focus,
.volunteer-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.volunteer-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.volunteer-list-page__filter-item {
		width: 100%;
	}

	.volunteer-list-page__filter-input,
	.volunteer-list-page__filter-select {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.volunteer-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
