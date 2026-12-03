<template>
	<div class="exchange-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">积分会员</span>
			<h1 class="exchange-list-page__title">充值记录</h1>
			<p class="exchange-list-page__desc">查看会员卡充值明细与支付统计，支持按状态、用户、订单号及时间筛选</p>
		</div>

		<div v-show="activeName === 'first'" class="nf-filter-card">
			<div class="exchange-list-page__filter-header">筛选条件</div>
			<div class="exchange-list-page__filter-body">
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">状态</span>
					<el-select
						class="exchange-list-page__filter-select"
						v-model="state"
						placeholder="请选择状态"
						@change="timeDate2()"
					>
						<el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">用户名称</span>
					<el-input
						class="exchange-list-page__filter-input"
						@keydown.enter.native="timeDate2"
						clearable
						placeholder="请输入用户名称"
						v-model="userName"
					></el-input>
				</div>
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">手机号</span>
					<el-input
						class="exchange-list-page__filter-input"
						@keydown.enter.native="timeDate2"
						clearable
						placeholder="请输入手机号"
						v-model="phone"
					></el-input>
				</div>
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">支付订单号</span>
					<el-input
						class="exchange-list-page__filter-input"
						@keydown.enter.native="timeDate2"
						clearable
						placeholder="请输入支付订单号"
						v-model="orderId"
					></el-input>
				</div>
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">支付方式</span>
					<el-select
						class="exchange-list-page__filter-select"
						v-model="classify"
						placeholder="请选择支付方式"
						@change="timeDate2()"
					>
						<el-option v-for="item in classifyList2" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">开始时间</span>
					<el-date-picker
						class="exchange-list-page__filter-date"
						v-model="startTime"
						align="right"
						type="date"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
					></el-date-picker>
				</div>
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">截止时间</span>
					<el-date-picker
						class="exchange-list-page__filter-date"
						v-model="endTime"
						align="right"
						type="date"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择截止时间"
					></el-date-picker>
				</div>
				<div class="exchange-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="timeDate2">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="clares">重置</el-button>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'sixth'" class="nf-filter-card">
			<div class="exchange-list-page__filter-header">统计筛选</div>
			<div class="exchange-list-page__filter-body">
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">查询维度</span>
					<el-select class="exchange-list-page__filter-select" v-model="flag" @change="animeDat3">
						<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="exchange-list-page__filter-item">
					<span class="exchange-list-page__filter-label">统计日期</span>
					<el-date-picker
						class="exchange-list-page__filter-date exchange-list-page__filter-date--wide"
						v-model="info.stockDate"
						align="right"
						type="date"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
						@change="animeSelect3"
					></el-date-picker>
				</div>
			</div>
		</div>

		<div class="exchange-list-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="会员卡充值记录" name="first">
					<div class="nf-table-card exchange-list-page__table-card">
						<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
							<el-table-column prop="id" label="编号" width="50"></el-table-column>
							<el-table-column label="支付类型">
								<template slot-scope="scope">
									<span class="exchange-list-page__tag" v-if="scope.row.type == 1">会员充值</span>
									<span class="exchange-list-page__tag" v-if="scope.row.type == 2">订单</span>
									<span class="exchange-list-page__tag" v-if="scope.row.type == 3">预约</span>
									<span class="exchange-list-page__tag" v-if="scope.row.type == 4">优惠券</span>
								</template>
							</el-table-column>
							<el-table-column prop="userName" label="用户名">
								<template slot-scope="scope">
									<span class="exchange-list-page__link" @click="updates(scope.row)">{{ scope.row.userName }}</span>
								</template>
							</el-table-column>
							<el-table-column prop="phone" label="手机号" width="250"></el-table-column>
							<el-table-column prop="orderId" label="充值订单号" width="200"></el-table-column>
							<el-table-column prop="money" label="充值金额"></el-table-column>
							<el-table-column prop="userId" label="会员编号"></el-table-column>
							<el-table-column label="分类">
								<template slot-scope="scope">
									<span class="exchange-list-page__tag" v-if="scope.row.classify == 1">app微信</span>
									<span class="exchange-list-page__tag" v-if="scope.row.classify == 2">微信公众号</span>
									<span class="exchange-list-page__tag" v-if="scope.row.classify == 3">微信小程序</span>
									<span class="exchange-list-page__tag" v-if="scope.row.classify == 4">支付宝</span>
								</template>
							</el-table-column>
							<el-table-column label="状态">
								<template slot-scope="scope">
									<span class="exchange-list-page__tag" v-if="scope.row.state == 0">待支付</span>
									<span class="exchange-list-page__tag" v-if="scope.row.state == 1">支付成功</span>
									<span class="exchange-list-page__tag" v-if="scope.row.state == 2">支付失败</span>
								</template>
							</el-table-column>
							<el-table-column prop="createTime" label="创建时间" width="170"></el-table-column>
							<el-table-column prop="payTime" label="支付时间" width="170"></el-table-column>
						</el-table>
						<div class="exchange-list-page__pagination">
							<el-pagination
								@size-change="handleSizeChange"
								@current-change="handleCurrentChange"
								:page-sizes="[10, 20, 30, 50, 100]"
								:page-size="limit"
								:current-page="page"
								layout="total,sizes, prev, pager, next,jumper"
								:total="tableData.totalCount"
							></el-pagination>
						</div>
					</div>
				</el-tab-pane>

				<el-tab-pane label="会员卡充值统计" name="sixth">
					<div class="nf-table-card exchange-list-page__stats-card">
						<el-row :gutter="12" class="exchange-list-page__kpi-row">
							<el-col :xs="12" :sm="12" :md="6">
								<div class="exchange-list-page__kpi-card">
									<div class="exchange-list-page__kpi-icon"><i class="el-icon-s-finance"></i></div>
									<div class="exchange-list-page__kpi-body">
										<div class="exchange-list-page__kpi-label">支付总金额</div>
										<div class="exchange-list-page__kpi-value">
											<span>{{ rechgeData.sumMoney ? rechgeData.sumMoney : 0 }}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="exchange-list-page__kpi-card">
									<div class="exchange-list-page__kpi-icon"><i class="el-icon-mobile-phone"></i></div>
									<div class="exchange-list-page__kpi-body">
										<div class="exchange-list-page__kpi-label">微信小程序支付金额</div>
										<div class="exchange-list-page__kpi-value">
											<span>{{ rechgeData.weiXinXCXMoney ? rechgeData.weiXinXCXMoney : 0 }}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="exchange-list-page__kpi-card">
									<div class="exchange-list-page__kpi-icon"><i class="el-icon-chat-dot-round"></i></div>
									<div class="exchange-list-page__kpi-body">
										<div class="exchange-list-page__kpi-label">微信APP支付金额</div>
										<div class="exchange-list-page__kpi-value">
											<span>{{ rechgeData.weiXinAppMoney ? rechgeData.weiXinAppMoney : 0 }}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="exchange-list-page__kpi-card">
									<div class="exchange-list-page__kpi-icon"><i class="el-icon-message"></i></div>
									<div class="exchange-list-page__kpi-body">
										<div class="exchange-list-page__kpi-label">微信公众号支付金额</div>
										<div class="exchange-list-page__kpi-value">
											<span>{{ rechgeData.weiXinGZHMoney ? rechgeData.weiXinGZHMoney : 0 }}</span>元
										</div>
									</div>
								</div>
							</el-col>
						</el-row>
						<el-row :gutter="12" class="exchange-list-page__kpi-row">
							<el-col :xs="12" :sm="12" :md="6">
								<div class="exchange-list-page__kpi-card">
									<div class="exchange-list-page__kpi-icon exchange-list-page__kpi-icon--info"><i class="el-icon-wallet"></i></div>
									<div class="exchange-list-page__kpi-body">
										<div class="exchange-list-page__kpi-label">支付宝APP支付金额</div>
										<div class="exchange-list-page__kpi-value">
											<span>{{ rechgeData.zhiFuBaoAppMoney ? rechgeData.zhiFuBaoAppMoney : 0 }}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="exchange-list-page__kpi-card">
									<div class="exchange-list-page__kpi-icon exchange-list-page__kpi-icon--info"><i class="el-icon-bank-card"></i></div>
									<div class="exchange-list-page__kpi-body">
										<div class="exchange-list-page__kpi-label">支付宝H5支付金额</div>
										<div class="exchange-list-page__kpi-value">
											<span>{{ rechgeData.zhiFuBaoH5Money ? rechgeData.zhiFuBaoH5Money : 0 }}</span>元
										</div>
									</div>
								</div>
							</el-col>
						</el-row>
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
				activeName: 'first',
				page: 1,
				limit: 10,
				tableDataLoading: true,
				dialogFormVisible: false,
				tableData: [],
				memberName: '',
				memberImg: '',
				memberId: '',
				sort: '',
				title: '添加',
				startTime: '',
				endTime: '',
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				state: -1,
				states: [{
						label: '全部',
						value: -1
					},
					{
						label: '待支付',
						value: 0
					},
					{
						label: '支付成功',
						value: 1
					},
					{
						label: '支付失败',
						value: 2
					}
				],
				userName: '',
				phone: '',
				orderId: '',
				classify: '',
				classifyList2: [{
						label: '全部',
						value: ''
					},
					{
						label: 'app微信',
						value: 1
					},
					{
						label: '微信公众号',
						value: 2
					},
					{
						label: '微信小程序',
						value: 3
					},
					{
						label: '支付宝',
						value: 4
					},
					{
						label: '支付宝H5',
						value: 5
					},
				],
				typeT:1,
				typeTs: [{
						label: '全部',
						value: ''
					},
					{
						label: '会员充值',
						value: 1
					},
					{
						label: '订单',
						value: 2
					},
					{
						label: '预约',
						value: 3
					},
					{
						label: '优惠券',
						value: 4
					}
				],
				rechgeData: {},
				flag: 1,
				flags: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
			}
		},
		methods: {
			handleClick(tab, event) {
				if (tab._props.label == '会员卡充值记录') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
				
				if (tab._props.label == '会员卡充值统计') {
					this.flag = 1
					this.rechSelect()
				}
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			//处理默认选中当前日期
			getNowTime2() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() - now.getMonth() //得到月份
				var date = now.getDate() - now.getDate() + 1 //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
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
			clares() {
				this.page = 1
				this.userName = ''
				this.phone = ''
				this.orderId = ''
				this.endTime = ''
				this.startTime = ''
				this.typeT =1
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {

				this.tableDataLoading = true
				if (this.endTime == '') {
					this.endTime = this.info.stockDate
				}
				if (this.startTime == '') {
					this.startTime = this.info2.stockDate2
				}
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRechargeByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'state': this.state,
						'userName': this.userName,
						'phone': this.phone,
						'orderId': this.orderId,
						'type': this.typeT,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			timeDate2() {
				this.dataSelect()
			},
			
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			// 充值统计
			rechSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/payUserMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.rechgeData = returnData
					}
				})
			},
			// 日期选择3
			animeDat3(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.rechSelect()
				}
				if (vanumber === 2) {
			
					this.flag = 2
					this.rechSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.rechSelect()
				}
			},
			animeSelect3() {
				this.rechSelect()
			},
			
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.exchange-list-page {
	overflow-x: hidden;
}

.exchange-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.exchange-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.exchange-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.exchange-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.exchange-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.exchange-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.exchange-list-page__filter-input {
	width: 200px;
}

.exchange-list-page__filter-select {
	width: 150px;
}

.exchange-list-page__filter-date {
	width: 160px;
}

.exchange-list-page__filter-date--wide {
	width: 200px;
}

.exchange-list-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.exchange-list-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.exchange-list-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.exchange-list-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.exchange-list-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.exchange-list-page__table-card,
.exchange-list-page__stats-card {
	margin-bottom: 0;
	margin-top: 0;
}

.exchange-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.exchange-list-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.exchange-list-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.exchange-list-page__tag {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.exchange-list-page__kpi-row {
	margin-bottom: 12px;
}

.exchange-list-page__kpi-row:last-child {
	margin-bottom: 0;
}

.exchange-list-page__kpi-card {
	display: flex;
	align-items: center;
	gap: 12px;
	padding: 16px;
	background: #fff;
	border: 1px solid var(--nf-border, #e8eaed);
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.04);
	margin-bottom: 12px;
}

.exchange-list-page__kpi-icon {
	flex-shrink: 0;
	display: flex;
	align-items: center;
	justify-content: center;
	width: 44px;
	height: 44px;
	border-radius: 8px;
	background: var(--nf-brand-lite, #ffe7e6);
	color: var(--nf-brand, #ff3530);
	font-size: 20px;
}

.exchange-list-page__kpi-icon--info {
	background: #f0f5ff;
	color: #597ef7;
}

.exchange-list-page__kpi-body {
	flex: 1;
	min-width: 0;
}

.exchange-list-page__kpi-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	margin-bottom: 6px;
	line-height: 1.4;
}

.exchange-list-page__kpi-value {
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-brand, #ff3530);
	line-height: 1.3;
}

.exchange-list-page__kpi-value span {
	margin-right: 4px;
}

.exchange-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.exchange-list-page >>> .el-table td,
.exchange-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.exchange-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.exchange-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.exchange-list-page >>> .el-input__inner:focus,
.exchange-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.exchange-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.exchange-list-page__filter-item {
		width: 100%;
	}

	.exchange-list-page__filter-input,
	.exchange-list-page__filter-select,
	.exchange-list-page__filter-date,
	.exchange-list-page__filter-date--wide {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.exchange-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
