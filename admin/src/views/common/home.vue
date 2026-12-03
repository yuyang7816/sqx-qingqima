<template>
	<div class="home-page">
		<div class="home-page__top">
			<div class="nf-page-hero home-page__hero">
				<span class="nf-page-badge">数据中心</span>
				<h1 class="home-page__title">数据概览</h1>
				<p class="home-page__desc">查看平台用户、资讯与活动核心指标，支持按天/月/年维度筛选分析</p>
			</div>
			<div class="nf-filter-card home-page__filter">
				<div class="home-page__filter-header">数据筛选</div>
				<div class="home-page__filter-body">
					<div class="home-page__filter-item">
						<span class="home-page__filter-label">查询维度</span>
						<el-select v-model="flag11" class="home-page__filter-select" @change="orderfenxi">
							<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="home-page__filter-item">
						<span class="home-page__filter-label">选择日期</span>
						<el-date-picker
							class="home-page__filter-date"
							v-model="info.stockDate"
							align="right"
							type="date"
							format="yyyy-MM-dd"
							value-format="yyyy-MM-dd"
							placeholder="选择日期"
							@change="animeOrder"
						></el-date-picker>
					</div>
				</div>
			</div>
		</div>

		<div class="home-page__kpi-section">
			<el-row :gutter="12" class="home-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon"><i class="el-icon-user"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">用户总数</div>
							<div class="home-page__kpi-value">{{ tableData.totalUsers ? tableData.totalUsers : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon"><i class="el-icon-user-solid"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">今日新增用户</div>
							<div class="home-page__kpi-value">{{ tableData.newUsers ? tableData.newUsers : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon"><i class="el-icon-s-data"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">本月新增用户</div>
							<div class="home-page__kpi-value">{{ tableData.monthUsers ? tableData.monthUsers : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon"><i class="el-icon-s-marketing"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">本年新增用户</div>
							<div class="home-page__kpi-value">{{ tableData.yearUsers ? tableData.yearUsers : 0 }}</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<el-row :gutter="12" class="home-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--info"><i class="el-icon-document"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">资讯总数</div>
							<div class="home-page__kpi-value">{{ tableData.messageCount ? tableData.messageCount : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--info"><i class="el-icon-circle-plus"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">资讯日新增</div>
							<div class="home-page__kpi-value">{{ tableData.nowMessageCount ? tableData.nowMessageCount : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--info"><i class="el-icon-time"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">资讯月新增</div>
							<div class="home-page__kpi-value">{{ tableData.monthMessageCount ? tableData.monthMessageCount : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--info"><i class="el-icon-folder"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">资讯年新增</div>
							<div class="home-page__kpi-value">{{ tableData.yearMessageCount ? tableData.yearMessageCount : 0 }}</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<el-row :gutter="12" class="home-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--activity"><i class="el-icon-date"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">活动总数</div>
							<div class="home-page__kpi-value">{{ tableData.activityCount ? tableData.activityCount : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--activity"><i class="el-icon-circle-plus-outline"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">活动日新增</div>
							<div class="home-page__kpi-value">{{ tableData.nowActivityCount ? tableData.nowActivityCount : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--activity"><i class="el-icon-s-flag"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">活动月新增</div>
							<div class="home-page__kpi-value">{{ tableData.monthActivityCount ? tableData.monthActivityCount : 0 }}</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="home-page__kpi-card">
						<div class="home-page__kpi-icon home-page__kpi-icon--activity"><i class="el-icon-star-on"></i></div>
						<div class="home-page__kpi-body">
							<div class="home-page__kpi-label">活动年新增</div>
							<div class="home-page__kpi-value">{{ tableData.yearActivityCount ? tableData.yearActivityCount : 0 }}</div>
						</div>
					</div>
				</el-col>
			</el-row>
		</div>

		<div class="nf-table-card home-page__analysis-card">
			<el-tabs v-model="activeName" @tab-click="handleClick" class="home-page__tabs">
				<el-tab-pane label="用户分析" name="first">
					<div class="home-page__stat-grid">
						<div class="home-page__stat-tile">
							<div class="home-page__stat-tile-label">总用户数量</div>
							<div class="home-page__stat-tile-value">{{ userStat1.count ? userStat1.count : 0 }}</div>
						</div>
						<div class="home-page__stat-tile">
							<div class="home-page__stat-tile-label">已认证用户</div>
							<div class="home-page__stat-tile-value">{{ userStat1.count1 ? userStat1.count1 : 0 }}</div>
						</div>
						<div class="home-page__stat-tile">
							<div class="home-page__stat-tile-label">未认证用户</div>
							<div class="home-page__stat-tile-value">{{ userStat1.count2 ? userStat1.count2 : 0 }}</div>
						</div>
					</div>
				</el-tab-pane>
				
				 <el-tab-pane label="活动分析" name="sixth">
					<div class="home-page__stat-grid">
						<div class="home-page__stat-tile">
							<div class="home-page__stat-tile-label">活动数量</div>
							<div class="home-page__stat-tile-value">{{ rechgeData.activityCount ? rechgeData.activityCount : 0 }}</div>
						</div>
						<div class="home-page__stat-tile">
							<div class="home-page__stat-tile-label">报名数量</div>
							<div class="home-page__stat-tile-value">{{ rechgeData.signUpCount ? rechgeData.signUpCount : 0 }}</div>
						</div>
					</div>
				</el-tab-pane>
				<!-- <el-tab-pane label="浏览量统计" name="seven">
					
					<el-table v-loading="tableDataLoading" :data="orderData.records">
						<el-table-column prop="id" label="编号" width="80">
							<template slot-scope="scope">
								{{scope.$index+1}}
							</template>
						</el-table-column>
						<el-table-column prop="title" label="文章标题">
						</el-table-column>
						
						<el-table-column prop="counts" label="浏览量" width="100">
						</el-table-column>
					</el-table>
					<div style="text-align: center;margin-top: 10px;">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="orderData.total">
						</el-pagination>
					</div>
				</el-tab-pane> -->
				<!--<el-tab-pane label="收益统计" name="eight">
					<el-row>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">订单支付金额</div>
									<div class="text_color">
										<span>{{shouyiData.ordersPayMoney ? shouyiData.ordersPayMoney : 0}}</span>元
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">商家收益</div>
									<div class="text_color">
										<span>{{shouyiData.ordersShopMoney ? shouyiData.ordersShopMoney : 0}}</span>元
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">分销金额</div>
									<div class="text_color">
										<span>{{shouyiData.ordersFenMoney ? shouyiData.ordersFenMoney : 0}}</span>元
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">平台收益</div>
									<div class="text_color">
										<span>{{shouyiData.ordersPingMoney ? shouyiData.ordersPingMoney : 0}}</span>元
									</div>
								</div>
							</div>
						</el-col>
					</el-row>
				</el-tab-pane>
				<el-tab-pane label="优惠券统计" name="nine">
					<el-row>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">新用户领取数量</div>
									<div class="text_color">
										<span>{{youhuiquanData.xyhCount ? youhuiquanData.xyhCount : 0}}</span>
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">邀请新用户数量</div>
									<div class="text_color">
										<span>{{youhuiquanData.yqxhCount ? youhuiquanData.yqxhCount : 0}}</span>
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">邀请用户下单数量</div>
									<div class="text_color">
										<span>{{youhuiquanData.yqxdCount ? youhuiquanData.yqxdCount : 0}}</span>
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">支付购买数量</div>
									<div class="text_color">
										<span>{{youhuiquanData.zfgmCount ? youhuiquanData.zfgmCount : 0}}</span>
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">积分兑换数量</div>
									<div class="text_color">
										<span>{{youhuiquanData.jfdhCount ? youhuiquanData.jfdhCount : 0}}</span>
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">上架赠送数量</div>
									<div class="text_color">
										<span>{{youhuiquanData.sjzsCount ? youhuiquanData.sjzsCount : 0}}</span>
									</div>
								</div>
							</div>
						</el-col>
					</el-row>
				</el-tab-pane> -->
			</el-tabs>
		</div>

		<div class="home-page__charts-grid">
			<div class="home-page__chart-card">
				<div class="home-page__chart-header">
					<span class="home-page__chart-title">用户增长折线图</span>
					<el-date-picker
						v-model="selectYear"
						:picker-options="pickerOptions"
						type="daterange"
						range-separator="至"
						start-placeholder="开始日期"
						end-placeholder="结束日期"
						@change="selectYears"
					></el-date-picker>
				</div>
				<div id="Chart1" class="home-page__chart-body" v-loading="tableDataLoading1"></div>
			</div>
			<div class="home-page__chart-card">
				<div class="home-page__chart-header">
					<span class="home-page__chart-title">公司增长折线图</span>
					<el-date-picker
						v-model="selectDayDate"
						:picker-options="pickerOptions"
						type="daterange"
						range-separator="至"
						start-placeholder="开始日期"
						end-placeholder="结束日期"
						@change="selectTime"
					></el-date-picker>
				</div>
				<div id="Chart2" class="home-page__chart-body" v-loading="tableDataLoading2"></div>
			</div>
		</div>
	</div>
</template>

<script>
	//按需加载echarts
	import * as echarts from 'echarts/core';
	import {
		ToolboxComponent,
		TooltipComponent,
		GridComponent,
		LegendComponent
	} from 'echarts/components';
	import {
		LineChart
	} from 'echarts/charts';
	import {
		UniversalTransition
	} from 'echarts/features';
	import {
		CanvasRenderer
	} from 'echarts/renderers';
	export default {
		data() {
			return {
				limit: 5,
				page: 1,
				tableData: {},
				tableData2: {
					list: [],
					totalCount: 0
				},
				colonelData: [],
				commodityData: [],
				userjfData: [],
				incomeData: [],
				activeName: 'first',
				tableDataLoading: true,
				
				usersumData: {},
				taskStat: {},
				data: '',
				time: '',
				platform: '',
				type: '',
				balance: -1,
				flag11: 1,
				flag: 2,
				info: {
					stockDate: this.getNowTime(), //日期
				},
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
				userStat: {},
				userStat1:{},
				phoneStat: 0,
				notphoneStat: 0, //未绑定手机号
				appStat: 0,
				weixinStat: 0,
				mpStat: 0,
				wapStat: 0,
				rechgeData: {},
				shouyiData: {},
				orderData: {},
				youhuiquanData:{},
				// 图表----------
				tableDataLoading1: true,
				tableDataLoading2: true,
				orderEcharts: {}, //订单折线图
				increaseEcharts: {}, //用户增长折线图
				selectDayDate: '',
				pickerOptions: {
					onPick: ({
						maxDate,
						minDate
					}) => {
						// 把选择的第一个日期赋值给一个变量。
						this.choiceDate = minDate.getTime()
						// 如何你选择了两个日期了，就把那个变量置空
						if (maxDate) this.choiceDate = ''
					},
					disabledDate: time => {
						// 如何选择了一个日期
						if (this.choiceDate) {
							// 7天的时间戳
							const one = 6 * 24 * 3600 * 1000
							// 当前日期 - one = 7天之前
							const minTime = this.choiceDate - one
							// 当前日期 + one = 7天之后
							const maxTime = this.choiceDate + one
							return (
								time.getTime() < minTime ||
								time.getTime() > maxTime
							)
						} else {
							return false
						}
					}
				},
				bodyStyle: {
					padding: '0'
				},
				selectYear: '',
				qiehuan_type: 1,
				lirunStat: {},
				datas:'',
			}
		},
		mounted() {

			if (this.flag11 === 1) {
				this.datas = this.info.stockDate
				this.userData()
				this.rechSelectZf()
			}
			if (this.flag11 === 2) {
				this.datas = this.info.stockDate.substring(0,7);
				this.userData()
				this.rechSelectZf()
			}
			if (this.flag11 === 3) {
				this.datas = this.info.stockDate.substring(0,4);
				
				this.userData()
				this.rechSelectZf()
				
			}
			this._getData() //用户统计

			this.getUserOrderEcharts();
			this.getUserIncreaseEcharts()
		},
		methods: {
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			updates1(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			updates2(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId2
					}
				})
			},
			handleSizeChange(val) {
				this.limit = val;
				this.rechSelectDd();
			},
			handleCurrentChange(val) {
				this.page = val;
				this.rechSelectDd();
			},
			
			
			// 用户分析选择日期
			animeDat() {
				this._getData()
			},
			// 订单分析选择日期
			animeOrder() {
				if (this.flag11 === 1) {
					this.datas = this.info.stockDate
					this.userData()
					this.rechSelectZf()
				}
				if (this.flag11 === 2) {
					this.datas = this.info.stockDate.substring(0,7);
					this.userData()
					this.rechSelectZf()
				}
				if (this.flag11 === 3) {
					this.datas = this.info.stockDate.substring(0,4);
					
					this.userData()
					this.rechSelectZf()
					
				}
				// this.rechSelectDd()
			},
			// 订单分析年月日
			orderfenxi() {
				console.log(this.flag)
				if (this.flag11 === 1) {
					this.datas = this.info.stockDate
					this.userData()
					this.rechSelectZf()
				}
				if (this.flag11 === 2) {
					this.datas = this.info.stockDate.substring(0,7);
					this.userData()
					this.rechSelectZf()
				}
				if (this.flag11 === 3) {
					this.datas = this.info.stockDate.substring(0,4);
					
					this.userData()
					this.rechSelectZf()
					
				}
			},
			// Tabs点击事件
			handleClick(tab, event) {
				
				
				if (tab._props.label == '用户分析') {
					// this.info.stockDate = this.getNowTime()
					this.userData()
				}
				if (tab._props.label == '活动分析') {
					// this.flag = 1
					this.rechSelectZf()
				}
				if (tab._props.label == '浏览量统计') {
					
					this.rechSelectDd()
				}
				
				
				

			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 用户统计
			_getData() {
				this.$http({
					url: this.$http.adornUrl('user/homeMessage'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data;
						this.tableData = returnData
					}
				})
			},
			
			// 用户分析
			userData() {
				// this.$http({
				// 	url: this.$http.adornUrl('word/selectWordCountStatisticsByTime'),
				// 	method: 'get',
				// 	params: this.$http.adornParams({
				// 		'time': this.info.stockDate,
				// 		'type': this.flag,
				// 	})
				// }).then(({
				// 	data
				// }) => {
				// 	let returnData = data.data;
				// 	this.userStat = returnData
				// })
				this.$http({
					url: this.$http.adornUrl('user/userMessage'),
					method: 'get',
					params: this.$http.adornParams({
						// 'time': this.info.stockDate,
						// 'type': this.flag11,
						'date':this.datas
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.userStat1 = returnData
				})
				
			},
		
			// 活动分析
			rechSelectZf() {
				this.$http({
					url: this.$http.adornUrl('user/activityCount'),
					method: 'get',
					params: this.$http.adornParams({
						// 'time': this.info.stockDate,
						// 'flag': this.flag11
						'date':this.datas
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
			// 浏览量统计
			rechSelectDd() {
				if(this.flag11 == 1){
					var times = this.info.stockDate
				}
				if(this.flag11 == 2){
					var times = this.info.stockDate.substring(0, 7)
				}
				if(this.flag11 == 3){
					var times = this.info.stockDate.substring(0, 4)
				}
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('word/selectWordViewCountByTime'),
					method: 'get',
					params: this.$http.adornParams({
						'time': times,
						'page':this.page,
						'limit': this.limit
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data
						this.orderData = returnData
					}
				})
			},
			//文章发布折线图
			getUserOrderEcharts(startTime, endTime) {
				this.tableDataLoading1 = true
				var times = this.info.stockDate.slice(0, 10)
				if (startTime) {
					var startTime = startTime
					var endTime = endTime
				} else {
					// var now = Date.parse(new Date())
					// var oldD = new Date(now)
					// // var year = oldD.getFullYear(); //得到年份
					// var year = this.info2.stockDate
					// // this.selectYear = year
					var now = Date.parse(new Date())
					// var choiceDate = (new Date(now)).getTime() / 1000;
					var choiceDate = Date.parse(new Date())
					var one = 6 * 24 * 3600 * 1000
					// 当前日期 - one = 7天之前
					var minTime = choiceDate - one
					var oldD = new Date(minTime)
					var year = oldD.getFullYear(); //得到年份
					var month = oldD.getMonth(); //得到月份
					var date = oldD.getDate(); //得到日期
					var hh = oldD.getHours() < 10 ? "0" + oldD.getHours() : oldD.getHours();
					var mm = oldD.getMinutes() < 10 ? "0" + oldD.getMinutes() : oldD.getMinutes();
					var ss = oldD.getSeconds() < 10 ? "0" + oldD.getSeconds() : oldD.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;

					var startTime = defaultDate
					var endTime = times
					this.selectYear = [startTime, endTime]
				}

				this.$http({
					url: this.$http.adornUrl('user/selectUserCountStatisticsByTime'),
					method: 'get',
					params: this.$http.adornParams({
						// 'time': year ? year : '',
						'startTime': startTime ? startTime : '',
						'endTime': endTime ? endTime : ''
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.orderEcharts = data.data
						//使用数据初始化图表
						this.setEcharts()
						this.tableDataLoading1 = false
					}
					// this.dataInfo = data.data
				})
			},
			//浏览量折线图
			getUserIncreaseEcharts(startTime, endTime) {
				this.tableDataLoading2 = true
				var times = this.info.stockDate.slice(0, 10)
				console.log('times', times)
				if (startTime) {
					var startTime = startTime
					var endTime = endTime
				} else {
					var now = Date.parse(new Date())
					// var choiceDate = (new Date(now)).getTime() / 1000;
					var choiceDate = Date.parse(new Date())
					var one = 6 * 24 * 3600 * 1000
					// 当前日期 - one = 7天之前
					var minTime = choiceDate - one
					var oldD = new Date(minTime)
					var year = oldD.getFullYear(); //得到年份
					var month = oldD.getMonth(); //得到月份
					var date = oldD.getDate(); //得到日期
					var hh = oldD.getHours() < 10 ? "0" + oldD.getHours() : oldD.getHours();
					var mm = oldD.getMinutes() < 10 ? "0" + oldD.getMinutes() : oldD.getMinutes();
					var ss = oldD.getSeconds() < 10 ? "0" + oldD.getSeconds() : oldD.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;

					var startTime = defaultDate
					var endTime = times
					this.selectDayDate = [startTime, endTime]
				}
				this.$http({
					url: this.$http.adornUrl('user/selectCompanyCountStatisticsByTime'),
					method: 'get',
					params: this.$http.adornParams({
						'startTime': startTime ? startTime : '',
						'endTime': endTime ? endTime : ''
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.increaseEcharts = data.data
						//使用数据初始化图表
						this.setEcharts2()
						this.tableDataLoading2 = false
					}
					// this.dataInfo = data.data
				})
			},
			//使用数据初始化图表
			setEcharts() {
				echarts.use([
					ToolboxComponent,
					TooltipComponent,
					GridComponent,
					LegendComponent,
					LineChart,
					CanvasRenderer,
					UniversalTransition
				]);

				var chartDom = document.getElementById('Chart1');
				var myChart = echarts.init(chartDom);
				var option;

				option = {
					tooltip: {
						trigger: 'axis'
					},
					legend: {
						data: ['用户增长量'],
						top: '5%'
					},
					grid: {
						left: '3%',
						right: '4%',
						bottom: '3%',
						containLabel: true
					},
					toolbox: {
						top: '3%',
						feature: {
							saveAsImage: {},

						}
					},
					xAxis: {
						type: 'category',
						boundaryGap: false,
						data: this.orderEcharts.year
					},
					yAxis: {
						type: 'value'
					},
					series: [{
							name: '用户增长量',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.userCountList
						},
						

					]
				};
				option && myChart.setOption(option);
			},
			//使用数据初始化图表
			setEcharts2() {
				echarts.use([
					ToolboxComponent,
					TooltipComponent,
					GridComponent,
					LegendComponent,
					LineChart,
					CanvasRenderer,
					UniversalTransition
				]);
				var chartDom = document.getElementById('Chart2');
				var myChart = echarts.init(chartDom);
				var option;

				option = {
					tooltip: {
						trigger: 'axis'
					},
					legend: {
						data: ['公司增长量'],
						top: '5%'
					},
					grid: {
						left: '3%',
						right: '4%',
						bottom: '3%',
						containLabel: true
					},
					toolbox: {
						top: '3%',
						feature: {
							saveAsImage: {},

						}
					},
					xAxis: {
						type: 'category',
						boundaryGap: false,
						data: this.increaseEcharts.year
					},
					yAxis: {
						type: 'value'
					},
					series: [{
						name: '公司增长量',
						type: 'line',
						stack: 'Total',
						data: this.increaseEcharts.companyCountList
					}, ]
				};

				option && myChart.setOption(option);
			},
			//根据年份筛选
			selectYears(e) {
				console.log(e, '`````````', this.info.stockDate)
				if (e == null) {
					this.getUserOrderEcharts()
				} else {
					var now = new Date(e[0]);
					var year = now.getFullYear(); //得到年份
					var month = now.getMonth(); //得到月份
					var date = now.getDate(); //得到日期
					var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
					var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
					var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					// var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
					var defaultDate = `${year}-${month}-${date}`;

					var now1 = new Date(e[1]);
					var year1 = now1.getFullYear(); //得到年份
					var month1 = now1.getMonth(); //得到月份
					var date1 = now1.getDate(); //得到日期
					var hh1 = now1.getHours() < 10 ? "0" + now1.getHours() : now1.getHours();
					var mm1 = now1.getMinutes() < 10 ? "0" + now1.getMinutes() : now1.getMinutes();
					var ss1 = now1.getSeconds() < 10 ? "0" + now1.getSeconds() : now1.getSeconds();
					month1 = month + 1;
					month1 = month.toString().padStart(2, "0");
					date1 = date1.toString().padStart(2, "0");
					var defaultDate1 = `${year1}-${month1}-${date1}`;

					let startTime = defaultDate
					let endTime = defaultDate1
					console.log(startTime, '`````````', endTime)
					this.getUserOrderEcharts(startTime, endTime)
				}
			},
			//根据日期区间筛选
			selectTime(e) {
				console.log(e)
				if (e == null) {
					this.getUserIncreaseEcharts()
				} else {
					var now = new Date(e[0]);
					var year = now.getFullYear(); //得到年份
					var month = now.getMonth(); //得到月份
					var date = now.getDate(); //得到日期
					var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
					var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
					var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					// var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
					var defaultDate = `${year}-${month}-${date}`;

					var now1 = new Date(e[1]);
					var year1 = now1.getFullYear(); //得到年份
					var month1 = now1.getMonth(); //得到月份
					var date1 = now1.getDate(); //得到日期
					var hh1 = now1.getHours() < 10 ? "0" + now1.getHours() : now1.getHours();
					var mm1 = now1.getMinutes() < 10 ? "0" + now1.getMinutes() : now1.getMinutes();
					var ss1 = now1.getSeconds() < 10 ? "0" + now1.getSeconds() : now1.getSeconds();
					month1 = month + 1;
					month1 = month.toString().padStart(2, "0");
					date1 = date1.toString().padStart(2, "0");
					var defaultDate1 = `${year1}-${month1}-${date1}`;

					let startTime = defaultDate
					let endTime = defaultDate1

					// let startTime = (new Date(e[0])).getTime() / 1000;
					// let endTime = (new Date(e[1])).getTime() / 1000;
					this.getUserIncreaseEcharts(startTime, endTime)
				}
			},
		}
	}
</script>

<style scoped>
.home-page {
	overflow-x: hidden;
}

.home-page__top {
	display: flex;
	flex-wrap: wrap;
	gap: 12px;
	margin-bottom: 12px;
}

.home-page__hero {
	flex: 1 1 280px;
	margin-bottom: 0;
}

.home-page__filter {
	flex: 0 1 320px;
	margin-bottom: 0;
}

.home-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.home-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.home-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.home-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.home-page__filter-item {
	display: flex;
	align-items: center;
	gap: 8px;
}

.home-page__filter-label {
	flex-shrink: 0;
	width: 64px;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
}

.home-page__filter-select,
.home-page__filter-date {
	flex: 1;
	min-width: 0;
}

.home-page__kpi-section {
	margin-bottom: 12px;
}

.home-page__kpi-row {
	margin-bottom: 12px;
}

.home-page__kpi-row:last-child {
	margin-bottom: 0;
}

.home-page__kpi-card {
	display: flex;
	align-items: center;
	gap: 12px;
	padding: 16px;
	background: #fff;
	border: 1px solid var(--nf-border, #e8eaed);
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
	margin-bottom: 12px;
	min-height: 88px;
}

.home-page__kpi-icon {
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

.home-page__kpi-icon--info {
	background: #f0f5ff;
	color: #597ef7;
}

.home-page__kpi-icon--activity {
	background: #fff7e6;
	color: #fa8c16;
}

.home-page__kpi-body {
	flex: 1;
	min-width: 0;
}

.home-page__kpi-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	margin-bottom: 6px;
	line-height: 1.4;
}

.home-page__kpi-value {
	font-size: 22px;
	font-weight: 600;
	color: var(--nf-brand, #ff3530);
	line-height: 1.2;
}

.home-page__analysis-card {
	margin-bottom: 12px;
}

.home-page__tabs {
	margin-bottom: 0;
}

.home-page >>> .home-page__tabs .el-tabs__header {
	margin-bottom: 0;
}

.home-page >>> .home-page__tabs .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.home-page >>> .home-page__tabs .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.home-page__stat-grid {
	display: grid;
	grid-template-columns: repeat(4, 1fr);
	gap: 12px;
	padding-top: 12px;
}

.home-page__stat-tile {
	padding: 16px;
	background: #f7f8fa;
	border: 1px solid var(--nf-border, #e8eaed);
	border-radius: 8px;
	text-align: center;
}

.home-page__stat-tile-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	margin-bottom: 8px;
}

.home-page__stat-tile-value {
	font-size: 20px;
	font-weight: 600;
	color: var(--nf-brand, #ff3530);
}

.home-page__charts-grid {
	display: grid;
	grid-template-columns: repeat(2, 1fr);
	gap: 12px;
}

.home-page__chart-card {
	background: #fff;
	border: 1px solid var(--nf-border, #e8eaed);
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
	overflow: hidden;
}

.home-page__chart-header {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 8px;
	padding: 12px 16px;
	border-bottom: 1px solid var(--nf-border, #e8eaed);
	background: #fafbfc;
}

.home-page__chart-title {
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
}

.home-page__chart-body {
	width: 100%;
	height: 300px;
	padding: 8px;
	box-sizing: border-box;
}

.home-page >>> .el-input__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 992px) {
	.home-page__stat-grid {
		grid-template-columns: repeat(2, 1fr);
	}
}

@media (max-width: 768px) {
	.home-page__top {
		flex-direction: column;
	}

	.home-page__filter {
		flex: 1 1 auto;
		width: 100%;
	}

	.home-page__charts-grid {
		grid-template-columns: 1fr;
	}

	.home-page__chart-header {
		flex-direction: column;
		align-items: flex-start;
	}

	.home-page__stat-grid {
		grid-template-columns: 1fr;
	}
}
</style>