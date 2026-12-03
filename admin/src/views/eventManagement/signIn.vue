<template>
	<div class="sign-in-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">活动管理</span>
			<h1 class="sign-in-page__title">签到列表</h1>
			<p class="sign-in-page__desc">查看与管理活动签到记录，支持按用户昵称、手机号、活动名称筛选</p>
		</div>

		<div class="nf-filter-card">
			<div class="sign-in-page__filter-header">筛选条件</div>
			<div class="sign-in-page__filter-body">
				<div class="sign-in-page__filter-item">
					<span class="sign-in-page__filter-label">用户昵称</span>
					<el-input
						class="sign-in-page__filter-input"
						@keydown.enter.native="select"
						placeholder="请输入用户昵称"
						v-model="minMoney"
						clearable
					></el-input>
				</div>
				<div class="sign-in-page__filter-item">
					<span class="sign-in-page__filter-label">手机号</span>
					<el-input
						class="sign-in-page__filter-input"
						@keydown.enter.native="select"
						placeholder="请输入手机号"
						v-model="maxMoney"
						clearable
					></el-input>
				</div>
				<div class="sign-in-page__filter-item">
					<span class="sign-in-page__filter-label">活动名称</span>
					<el-input
						class="sign-in-page__filter-input"
						@keydown.enter.native="select"
						placeholder="请输入活动名称"
						v-model="couponName"
						clearable
					></el-input>
				</div>
				<div class="sign-in-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="select">刷新</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card sign-in-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column prop="id" label="编号" width="80"></el-table-column>
				<el-table-column prop="userName" label="签到用户">
					<template slot-scope="scope">
						<span
							v-if="scope.row.userName"
							class="sign-in-page__link"
							@click="updatesvideo(scope.row.userId)"
						>{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号"></el-table-column>
				<el-table-column prop="title" label="活动名称"></el-table-column>
				<el-table-column prop="createAt" label="签到时间"></el-table-column>
			</el-table>
			<div class="sign-in-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="limit"
					:current-page="page"
					layout="total,sizes, prev, pager, next,jumper"
					:total="tableData.total"
				></el-pagination>
			</div>
		</div>

		<el-dialog title="任务拒绝" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">拒绝理由：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入拒绝理由"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				content: '',
				status: '',
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待审核'
					}, {
						value: 1,
						label: '审核成功'
					}, {
						value: 2,
						label: '拒绝'
					}
				],
				userName: '',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				checkBoxData: [],
				couponName: '',
				homeData1: [{
						id: 0,
						name: '全部'
					},
					{
						id: 1,
						name: '发起中'
					},
					{
						id: 2,
						name: '匹配成功'
					},
					{
						id: 3,
						name: '取消约玩'
					}
				],
				status: 0,
				maxMoney: '',
				minMoney: '',
				times: '',
				sex: 0,
				sexList: [{
						value: 0,
						label: '不限'
					},
					{
						value: 1,
						label: '男'
					}, {
						value: 2,
						label: '女'
					}
				],
			}
		},
		methods: {
			updatesvideo(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}
			},
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			cleans() {
				this.page = 1
				this.couponName = ''
				this.userName = ''
				this.maxMoney = ''
				this.minMoney = ''
				this.dataSelect()
			},
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl(`message/selectActivitySignList`),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': 110,
						'platform': '',
						'activityName': this.couponName,
						'userName': this.minMoney,
						'phone': this.maxMoney
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			animeDat2(state) {
				this.dataSelect()
			},
			cancelOrder(row, status) {
				let content = '确定取消此订单'
				this.$confirm(content, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activityApply/cancelActivityApply'),
						method: 'post',
						params: this.$http.adornParams({
							'activityApplyId': row.activityApplyId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			},
			deleteOrder(row) {
				this.$confirm('确定删除此订单', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activityApply/deleteActivityApply'),
						method: 'post',
						params: this.$http.adornParams({
							'activityApplyId': row.activityApplyId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.sign-in-page {
	overflow-x: hidden;
}

.sign-in-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.sign-in-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.sign-in-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.sign-in-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.sign-in-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.sign-in-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.sign-in-page__filter-input {
	width: 200px;
}

.sign-in-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.sign-in-page__table-card {
	margin-bottom: 0;
}

.sign-in-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.sign-in-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.sign-in-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.sign-in-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.sign-in-page >>> .el-table td,
.sign-in-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.sign-in-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.sign-in-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.sign-in-page >>> .el-input__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.sign-in-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.sign-in-page__filter-item {
		width: 100%;
	}

	.sign-in-page__filter-input {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.sign-in-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
