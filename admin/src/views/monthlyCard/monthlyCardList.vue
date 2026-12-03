<template>
	<div class="monthly-card-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">卡券管理</span>
			<h1 class="monthly-card-list-page__title">卡券赠送列表</h1>
			<p class="monthly-card-list-page__desc">查看管理员赠送卡券记录，支持按卡券名称、赠送用户及电话筛选查询</p>
		</div>

		<div class="nf-filter-card">
			<div class="monthly-card-list-page__filter-header">筛选条件</div>
			<div class="monthly-card-list-page__filter-body">
				<div class="monthly-card-list-page__filter-item">
					<span class="monthly-card-list-page__filter-label">卡券名称</span>
					<el-input
						class="monthly-card-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入卡券名称"
						v-model="couponName"
					></el-input>
				</div>
				<div class="monthly-card-list-page__filter-item">
					<span class="monthly-card-list-page__filter-label">赠送用户电话</span>
					<el-input
						class="monthly-card-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入赠送用户电话"
						v-model="phone"
					></el-input>
				</div>
				<div class="monthly-card-list-page__filter-item">
					<span class="monthly-card-list-page__filter-label">赠送用户</span>
					<el-input
						class="monthly-card-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入赠送用户"
						v-model="userName"
					></el-input>
				</div>
				<div class="monthly-card-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card monthly-card-list-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column prop="recordId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="cardName" label="卡券名称" width="150">
				</el-table-column>
				<el-table-column prop="sysUserName" label="操作用户">
				</el-table-column>
				<el-table-column prop="userName" label="赠送用户">
					<template slot-scope="scope">
						<span
							class="monthly-card-list-page__link"
							@click="updates(scope.row)"
							v-if="scope.row.userName"
						>{{ scope.row.userName }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="userPhone" label="赠送用户电话">
				</el-table-column>
				<el-table-column prop="num" label="赠送数量">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="150">
				</el-table-column>
			</el-table>
			<div class="monthly-card-list-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="size"
					:current-page="page"
					layout="total,sizes, prev, pager, next"
					:total="tableData.total"
				></el-pagination>
			</div>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				couponName: '',
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				phone: '',
				status: '',
				statesnum: [{
						label: '全部',
						value: ''
					},
					{
						label: '未使用',
						value: 0
					},
					{
						label: '已使用',
						value: 1
					},
					{
						label: '已过期',
						value: 2
					},
				],
				userName: '',
			}
		},

		methods: {
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 查询
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.phone = ''
				this.userName = ''
				this.couponName = ''
				this.dataSelect()
			},
			// 刷新
			refresh() {
				this.dataSelect()
			},
			//获取已发布优惠券数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/giveCardRecord/getCardRecordList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'cardName': this.couponName,
						'userPhone': this.phone,
						'userName': this.userName,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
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
.monthly-card-list-page {
	overflow-x: hidden;
}

.monthly-card-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.monthly-card-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.monthly-card-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.monthly-card-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.monthly-card-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.monthly-card-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.monthly-card-list-page__filter-input {
	width: 200px;
}

.monthly-card-list-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.monthly-card-list-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.monthly-card-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.monthly-card-list-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.monthly-card-list-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.monthly-card-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.monthly-card-list-page >>> .el-table td,
.monthly-card-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.monthly-card-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.monthly-card-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.monthly-card-list-page >>> .el-input__inner:focus,
.monthly-card-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.monthly-card-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.monthly-card-list-page__filter-item {
		width: 100%;
	}

	.monthly-card-list-page__filter-input {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.monthly-card-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
