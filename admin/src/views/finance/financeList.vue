<template>
	<div class="finance-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">财务中心</span>
			<h1 class="finance-list-page__title">财务中心</h1>
			<p class="finance-list-page__desc">管理提现申请、支付记录与财务统计，支持筛选、转账、退款及数据导出</p>
		</div>

		<div v-show="activeName === 'first'" class="nf-filter-card">
			<div class="finance-list-page__filter-header">筛选条件</div>
			<div class="finance-list-page__filter-body">
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">支付宝账号</span>
					<el-input class="finance-list-page__filter-input" @keydown.enter.native="phoneSelect" clearable
						placeholder="请输入支付宝账号" v-model="zhifubao"></el-input>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">支付宝名称</span>
					<el-input class="finance-list-page__filter-input" @keydown.enter.native="phoneSelect" clearable
						placeholder="请输入支付宝名称" v-model="zhifubaoName"></el-input>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">提现类型</span>
					<el-select class="finance-list-page__filter-select" v-model="classify" placeholder="请选择提现类型"
						@change="phoneSelect(classify)">
						<el-option v-for="item in classifyList" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">用户类型</span>
					<el-select class="finance-list-page__filter-select" v-model="userType" placeholder="请选择用户类型"
						@change="phoneSelect()">
						<el-option v-for="item in userTypeList" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">状态</span>
					<el-select class="finance-list-page__filter-select" v-model="state1" placeholder="请选择状态"
						@change="phoneSelect(state)">
						<el-option v-for="item in states1" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">开始时间</span>
					<el-date-picker class="finance-list-page__filter-date" v-model="startTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
					</el-date-picker>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">截止时间</span>
					<el-date-picker class="finance-list-page__filter-date" v-model="endTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
					</el-date-picker>
				</div>
				<div class="finance-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="phoneSelect">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans2">重置</el-button>
					<el-button size="small" type="warning" icon="el-icon-download" @click="exportBtn">导出Excel</el-button>
					<el-button size="small" type="primary" icon="el-icon-money"
						@click="transferClcik()" :disabled="checkBoxData.length <= 0 || !isAuth('financeList:transfer')">
						批量转账
					</el-button>
					<el-button size="small" type="primary" icon="el-icon-bank-card"
						@click="transferClcikXx()" :disabled="checkBoxData.length <= 0 || !isAuth('financeList:transfer')">
						批量线下转账
					</el-button>
				</div>
			</div>
			<div class="finance-list-page__tips">
				<p class="finance-list-page__tip finance-list-page__tip--danger">* 线下转账提示：支付宝线下转账成功 核对状态后点击线下转账 请一定注意如果线下转账了 不要再点击转账 否则造成损失自己承担</p>
				<p class="finance-list-page__tip finance-list-page__tip--warn">* 导出订单提示：导出订单前请进行时间或者状态等筛选，否则导出订单量过多易出现卡顿或系统崩溃</p>
			</div>
		</div>

		<div v-show="activeName === 'third'" class="nf-filter-card">
			<div class="finance-list-page__filter-header">统计筛选</div>
			<div class="finance-list-page__filter-body">
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">查询维度</span>
					<el-select class="finance-list-page__filter-select" v-model="flag" @change="animeDat2">
						<el-option v-for="item in flags" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">统计日期</span>
					<el-date-picker class="finance-list-page__filter-date finance-list-page__filter-date--wide"
						v-model="info1.stockDate1" align="right" type="date" format="yyyy-MM-dd"
						value-format="yyyy-MM-dd" placeholder="选择开始时间" @change="animeSelect2">
					</el-date-picker>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'sixth'" class="nf-filter-card">
			<div class="finance-list-page__filter-header">统计筛选</div>
			<div class="finance-list-page__filter-body">
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">查询维度</span>
					<el-select class="finance-list-page__filter-select" v-model="flag" @change="animeDat3">
						<el-option v-for="item in flags" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">统计日期</span>
					<el-date-picker class="finance-list-page__filter-date finance-list-page__filter-date--wide"
						v-model="info1.stockDate1" align="right" type="date" format="yyyy-MM-dd"
						value-format="yyyy-MM-dd" placeholder="选择开始时间" @change="animeSelect3">
					</el-date-picker>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'fourth'" class="nf-filter-card">
			<div class="finance-list-page__filter-header">筛选条件</div>
			<div class="finance-list-page__filter-body">
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">支付类型</span>
					<el-select class="finance-list-page__filter-select" v-model="typeT" placeholder="请选择状态"
						@change="timeDate()">
						<el-option v-for="item in typeTs" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">状态</span>
					<el-select class="finance-list-page__filter-select" v-model="state" placeholder="请选择状态"
						@change="timeDate()">
						<el-option v-for="item in states" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">用户名称</span>
					<el-input class="finance-list-page__filter-input" @keydown.enter.native="timeDate" clearable
						placeholder="请输入用户名称" v-model="userName"></el-input>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">手机号</span>
					<el-input class="finance-list-page__filter-input" @keydown.enter.native="timeDate" clearable
						placeholder="请输入手机号" v-model="phone"></el-input>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">支付订单号</span>
					<el-input class="finance-list-page__filter-input" @keydown.enter.native="timeDate" clearable
						placeholder="请输入支付订单号" v-model="orderId"></el-input>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">支付方式</span>
					<el-select class="finance-list-page__filter-select" v-model="classify" placeholder="请选择支付方式"
						@change="timeDate()">
						<el-option v-for="item in classifyList2" :key="item.value" :label="item.label"
							:value="item.value"></el-option>
					</el-select>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">开始时间</span>
					<el-date-picker class="finance-list-page__filter-date" v-model="startTime" align="right"
						type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
					</el-date-picker>
				</div>
				<div class="finance-list-page__filter-item">
					<span class="finance-list-page__filter-label">截止时间</span>
					<el-date-picker class="finance-list-page__filter-date" v-model="endTime" align="right" type="date"
						format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
					</el-date-picker>
				</div>
				<div class="finance-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="timeDate">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="clares">重置</el-button>
				</div>
			</div>
		</div>

		<div class="finance-list-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="提现管理" name="first">
					<div class="nf-table-card finance-list-page__table-card">
						<el-table @selection-change="changeFun" v-loading="tableDataLoading" :data="tableData" stripe>
							<el-table-column type="selection"></el-table-column>
							<el-table-column fixed prop="id" label="编号" width="80"></el-table-column>
							<el-table-column prop="zhifubao" label="支付宝账号" width="150">
								<template slot-scope="scope">
									<span class="finance-list-page__link"
										@click="updates(scope.row)">{{scope.row.zhifubao ? scope.row.zhifubao : '暂无'}}</span>
								</template>
							</el-table-column>
							<el-table-column prop="zhifubaoName" label="支付宝名称" width="100">
								<template slot-scope="scope">
									<span>{{scope.row.zhifubaoName ? scope.row.zhifubaoName : '暂无'}}</span>
								</template>
							</el-table-column>
							<el-table-column prop="cardFront" label="收款二维码" width="150">
								<template slot-scope="scope">
									<div v-if="scope.row.wxImg == null || scope.row.wxImg == ''">暂无图片</div>
									<div v-if="scope.row.wxImg" style="display:flex;flex-wrap: wrap;">
										<el-popover placement="top-start" title="" trigger="hover">
											<img style="width: 50px; height: 50px" :src="scope.row.wxImg" alt="" slot="reference">
											<img style="width: 200px; height: 200px" :src="scope.row.wxImg" alt="">
										</el-popover>
									</div>
								</template>
							</el-table-column>
							<el-table-column prop="userType" label="用户类型" width="100">
								<template slot-scope="scope">
									<span v-if="scope.row.userType == 1">用户</span>
									<span v-else-if="scope.row.userType == 2">商家</span>
								</template>
							</el-table-column>
							<el-table-column prop="classify" label="提现方式" width="100">
								<template slot-scope="scope">
									<span v-if="scope.row.classify == 1">支付宝</span>
									<span v-else-if="scope.row.classify == 2">微信小程序</span>
									<span v-else-if="scope.row.classify == 3">微信公众号</span>
									<span v-else>暂无</span>
								</template>
							</el-table-column>
							<el-table-column prop="money" label="提现金额" width="100"></el-table-column>
							<el-table-column prop="state" label="状态" width="100">
								<template slot-scope="scope">
									<span class="finance-list-page__link" v-if="scope.row.state == 0">待转账</span>
									<span v-if="scope.row.state == 1">已转账</span>
									<span v-if="scope.row.state == -1">已拒绝</span>
								</template>
							</el-table-column>
							<el-table-column prop="refund" label="拒绝原因" width="220"></el-table-column>
							<el-table-column prop="createAt" label="申请时间" width="170"></el-table-column>
							<el-table-column prop="outAt" label="转账/拒绝时间" width="180"></el-table-column>
							<el-table-column prop="orderNumber" label="转账订单号" width="150"></el-table-column>
							<el-table-column fixed="right" label="操作" width="150">
								<template slot-scope="scope">
									<el-button size="mini" type="primary"
										:disabled="!isAuth('financeList:transfer') || scope.row.state != 0"
										@click="batch(scope.row)">转账</el-button>
									<el-button size="mini" type="primary"
										:disabled="!isAuth('financeList:refund') || scope.row.state != 0"
										@click="refund(scope.row)">拒绝</el-button>
									<el-button size="mini" type="primary"
										:disabled="!isAuth('financeList:transfer') || scope.row.state != 0"
										@click="batchXx(scope.row)" class="finance-list-page__action-btn">线下转账</el-button>
								</template>
							</el-table-column>
						</el-table>
						<div class="finance-list-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
								layout="total,sizes, prev, pager, next,jumper" :total="totalnum">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>

				<el-tab-pane label="提现统计" name="third">
					<div class="nf-table-card finance-list-page__stats-card">
						<el-row :gutter="12" class="finance-list-page__kpi-row">
							<el-col :xs="12" :sm="12" :md="8">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon"><i class="el-icon-s-finance"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">累计提现金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{withdrawData.sumMoney}}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="8">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon"><i class="el-icon-document"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">提现次数</div>
										<div class="finance-list-page__kpi-value">
											<span>{{withdrawData.countMoney}}</span>笔
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="8">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon finance-list-page__kpi-icon--info"><i class="el-icon-time"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">待转账次数</div>
										<div class="finance-list-page__kpi-value">
											<span>{{withdrawData.stayMoney}}</span>笔
										</div>
									</div>
								</div>
							</el-col>
						</el-row>
					</div>
				</el-tab-pane>

				<el-tab-pane label="支付统计" name="sixth">
					<div class="nf-table-card finance-list-page__stats-card">
						<el-row :gutter="12" class="finance-list-page__kpi-row">
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon"><i class="el-icon-s-finance"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">支付总金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.sumMoney ? rechgeData.sumMoney : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon"><i class="el-icon-mobile-phone"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">微信小程序支付金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.weiXinXCXMoney ? rechgeData.weiXinXCXMoney : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon"><i class="el-icon-chat-dot-round"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">微信APP支付金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.weiXinAppMoney ? rechgeData.weiXinAppMoney : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon"><i class="el-icon-message"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">微信公众号支付金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.weiXinGZHMoney ? rechgeData.weiXinGZHMoney : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
						</el-row>
						<el-row :gutter="12" class="finance-list-page__kpi-row">
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon finance-list-page__kpi-icon--info"><i class="el-icon-wallet"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">支付宝APP支付金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.zhiFuBaoAppMoney ? rechgeData.zhiFuBaoAppMoney : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon finance-list-page__kpi-icon--info"><i class="el-icon-bank-card"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">支付宝H5支付金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.zhiFuBaoH5Money ? rechgeData.zhiFuBaoH5Money : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon finance-list-page__kpi-icon--info"><i class="el-icon-coin"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">系统充值</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.xiTongMoney ? rechgeData.xiTongMoney : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
							<el-col :xs="12" :sm="12" :md="6">
								<div class="finance-list-page__kpi-card">
									<div class="finance-list-page__kpi-icon finance-list-page__kpi-icon--info"><i class="el-icon-refresh-left"></i></div>
									<div class="finance-list-page__kpi-body">
										<div class="finance-list-page__kpi-label">退款金额</div>
										<div class="finance-list-page__kpi-value">
											<span>{{rechgeData.refundMoney ? rechgeData.refundMoney : 0}}</span>元
										</div>
									</div>
								</div>
							</el-col>
						</el-row>
					</div>
				</el-tab-pane>

				<el-tab-pane label="支付记录" name="fourth">
					<div class="nf-table-card finance-list-page__table-card">
						<el-table v-loading="tableDataLoading" :data="rechargeData.list" stripe>
							<el-table-column fixed prop="id" label="编号" width="80"></el-table-column>
							<el-table-column label="支付类型">
								<template slot-scope="scope">
									<span class="finance-list-page__tag" v-if="scope.row.type == 1">会员卡充值</span>
									<span class="finance-list-page__tag" v-if="scope.row.type == 2">订单</span>
									<span class="finance-list-page__tag" v-if="scope.row.type == 3">预约</span>
									<span class="finance-list-page__tag" v-if="scope.row.type == 4">优惠券</span>
									<span class="finance-list-page__tag" v-if="scope.row.type == 5">结束</span>
									<span class="finance-list-page__tag" v-if="scope.row.type == 6">补费</span>
								</template>
							</el-table-column>
							<el-table-column prop="userName" label="用户名称">
								<template slot-scope="scope">
									<span class="finance-list-page__link"
										@click="updates(scope.row)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
								</template>
							</el-table-column>
							<el-table-column prop="phone" label="手机号" width="250"></el-table-column>
							<el-table-column prop="orderId" label="支付订单号" width="250"></el-table-column>
							<el-table-column prop="money" label="支付金额" width="100"></el-table-column>
							<el-table-column prop="refundMoney" label="退款金额" width="100"></el-table-column>
							<el-table-column label="支付方式" width="120">
								<template slot-scope="scope">
									<span class="finance-list-page__tag" v-if="scope.row.classify == 1">app微信</span>
									<span class="finance-list-page__tag" v-else-if="scope.row.classify == 2">微信公众号</span>
									<span class="finance-list-page__tag" v-else-if="scope.row.classify == 3">微信小程序</span>
									<span class="finance-list-page__tag" v-else-if="scope.row.classify == 4">支付宝</span>
									<span class="finance-list-page__tag" v-else-if="scope.row.classify == 5">支付宝H5</span>
									<span class="finance-list-page__tag" v-else-if="scope.row.classify == 6">系统充值</span>
									<span class="finance-list-page__tag" v-else>暂无</span>
								</template>
							</el-table-column>
							<el-table-column label="状态" width="120">
								<template slot-scope="scope">
									<span class="finance-list-page__tag" v-if="scope.row.state == 0">待支付</span>
									<span class="finance-list-page__tag" v-if="scope.row.state == 1">支付成功</span>
									<span class="finance-list-page__tag" v-if="scope.row.state == 2">支付失败</span>
								</template>
							</el-table-column>
							<el-table-column prop="createTime" label="创建时间" width="170"></el-table-column>
							<el-table-column prop="payTime" label="支付时间" width="170"></el-table-column>
							<el-table-column fixed="right" label="操作" width="100">
								<template slot-scope="scope">
									<el-button size="mini" type="primary"
										:disabled="!isAuth('financeList:transfer')&&!scope.row.refundMoney"
										v-if="scope.row.refundMoney<scope.row.money&&scope.row.state==1&&scope.row.classify != 6"
										@click="batchTk(scope.row)" class="finance-list-page__action-btn">退款</el-button>
								</template>
							</el-table-column>
						</el-table>
						<div class="finance-list-page__pagination">
							<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
								:page-sizes="[5, 10, 15]" :page-size="limit" :current-page="page"
								layout="total,sizes, prev, pager, next,jumper" :total="rechargeData.totalCount">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>
			</el-tabs>
		</div>

		<el-dialog title="拒绝" :visible.sync="dialogFormVisible" center>
			<el-form :model="form">
				<el-form-item label="拒绝原因：" :label-width="formLabelWidth">
					<el-input v-model="form.content" type="textarea" rows="4" placeholder="请输入拒绝原因"
						style="width:65%;"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refundNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>

		<el-dialog title="退款弹框" :visible.sync="dialogFormVisibleTk" center>
			<el-form :model="form">
				<el-form-item label="退款金额：" :label-width="formLabelWidth">
					<el-input v-model="form.content" type="text" placeholder="请输入退款金额" style="width:65%;"></el-input>
					<div class="finance-list-page__tip finance-list-page__tip--danger">* 当前可退款金额为：{{refundMoney}}</div>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleTk = false">取 消</el-button>
				<el-button type="primary" @click="tuikuanNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				balance: -1,
				zhifubao: '',
				tkstatus: -1,
				state: 1,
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
				state1: '',
				states1: [{
						label: '全部',
						value: ''
					},

					{
						label: '待提现',
						value: 0
					},
					{
						label: '提现成功',
						value: 1
					},
					{
						label: '拒绝提现',
						value: -1
					}
				],
				classify: '',
				classifyList: [{
						label: '全部',
						value: ''
					},
					{
						label: '支付宝',
						value: 1
					},
					{
						label: '微信',
						value: 2
					}
				],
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
					{
						label: '系统充值',
						value: 6
					},
				],
				userType: '',
				userTypeList: [{
						label: '全部',
						value: ''
					},
					{
						label: '用户',
						value: 1
					},
					{
						label: '商家',
						value: 2
					}
				],
				zhifubaoName: '',
				content: '',
				startTime: '',
				endTime: '',
				cashId: '',
				type: -1,
				totalnum: 0,
				totalnum2: 0,
				sqxTotal: '',
				userTotal: '',
				taunTotal: '',
				relationId: '',
				sumMoneyByTime: '',
				money: '',
				activeName: 'first',
				formLabelWidth: '200px',
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				tableDataLoading: false,
				tableData: [],
				rechargeData: {},
				rechgeData: {},
				withdrawData: {},
				depositData: [],
				MoneyData: {},
				checkBoxData: [], //多选框选择的值
				flag: 1,
				form: {
					cashId: '',
					content: '',
				},
				form2: {
					id: '',
					money: '',
					createTime: ''
				},
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info1: {
					stockDate1: this.getNowTime1(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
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
				userName: '',
				phone: '',
				orderId: '',
				typeT: '',
				typeTs: [{
						label: '全部',
						value: ''
					},
					{
						label: '会员卡充值',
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
					},
					{
						label: '结束',
						value: 5
					},
					{
						label: '补费',
						value: 6
					}
				],
				dialogFormVisibleTk: false,
				refundMoney: '',
				tkMoney: '',
				payDetailsId: '',
			}
		},
		methods: {
			// 会员详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			// 批量转账
			transferClcik(id) {

				var ids = id ? [id] : this.checkBoxData.map(item => {
					return item.id
				})
				for (var i in ids) {
					this.$http({
						url: this.$http.adornUrl(`cash/alipay/${ids[i]}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'warning'
							})
							return
						}
						if (data.code == 9999) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'error'
							})
							return
						}
					})
				}
			},
			// 批量线下转账
			transferClcikXx(id) {
				var ids = id ? [id] : this.checkBoxData.map(item => {
					return item.id
				})
				console.log('ids', ids)
				this.$confirm(`确定批量线下转账?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('cash/outCash'),
						method: 'post',
						params: this.$http.adornParams({
							'cashOutIds': ids.toString()
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '操作成功',
								type: 'warning'
							})
							this.dataSelect()
							return
						} else {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'error'
							})
						}
					})
				})
			},
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			//转账
			batch(row) {
				if (row.state == 1) {
					this.$message({
						message: '已转账，请勿重复操作！',
						type: 'error',
						duration: 1500
					})
					return
				}
				this.$confirm(`确定转账?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`cash/alipay/${row.id}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: data.msg,
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
						if (data.code == 9999) {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
						if (data.code == 500) {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
					})
				})
			},
			// 拒绝
			refund(row) {
				if (row.state == -1) {
					this.$message({
						message: '已拒绝，请勿重复操作！',
						type: 'error',
						duration: 1500
					})
				} else {
					this.dialogFormVisible = true
					this.form.cashId = row.id
				}
			},
			// 拒绝操作
			refundNoticeTo() {
				if (this.form.content == '') {
					this.$message({
						message: '请输入拒绝原因',
						type: 'error',
						duration: 1500
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl(`cash/refund/${this.form.cashId}/${this.form.content}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}
					if (data.code == 500) {
						this.dialogFormVisible = false
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}
					if (data.code == -100) {
						this.dialogFormVisible = false
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}
				})
			},

			// 日期选择
			animeDat(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.incomeSelect()
				}
				if (vanumber === 2) {
					this.flag = 2
					this.incomeSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.incomeSelect()
				}
			},
			// 日期选择2
			animeDat2(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.withdrawSelect()
				}
				if (vanumber === 2) {

					this.flag = 2
					this.withdrawSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.withdrawSelect()
				}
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
			animeSelect() {
				this.incomeSelect()
			},
			animeSelect2() {
				this.withdrawSelect()
			},
			animeSelect3() {
				this.rechSelect()
			},
			//处理默认选中当前日期
			getNowTime1() {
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
				var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			getNowTime2() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			//处理默认选中当前日期
			getNowTime() {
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
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange1(val) {
				this.limit = val
				this.rechargeSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.rechargeSelect()
			},
			handleClick(tab, event) {
				if (tab._props.label == '提现管理') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
				if (tab._props.label == '收入统计') {
					this.flag = 1
					this.incomeSelect()
				}
				if (tab._props.label == '支付统计') {
					this.flag = 1
					this.rechSelect()
				}
				if (tab._props.label == '提现统计') {
					this.flag = 1
					this.withdrawSelect()
				}
				if (tab._props.label == '支付记录') {
					this.page = 1
					this.limit = 10

					this.userName = ''
					this.phone = ''
					this.orderId = ''
					this.typeT = ''
					this.rechargeSelect()
				}
			},
			timeDate() {
				this.page = 1
				this.rechargeSelect()
			},
			clares() {
				this.page = 1
				this.userName = ''
				this.phone = ''
				this.orderId = ''
				this.typeT = ''
				this.rechargeSelect()
			},
			// 查询
			phoneSelect() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans2() {
				this.zhifubao = ''
				this.zhifubaoName = ''
				this.state1 = ''
				this.classify = ''
				this.userType = ''
				this.page = 1
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				var endTime = this.endTime
				if (this.endTime != '') {
					endTime = this.endTime + " 23:59:59"
				}
				this.$http({
					url: this.$http.adornUrl('cash/selectPayDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'zhifubaoName': this.zhifubaoName,
						'zhifubao': this.zhifubao,
						'classify': this.classify,
						'state': this.state1,
						'startTime': this.startTime,
						'endTime': endTime,
						'userType': this.userType,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData.list
					this.totalnum = returnData.totalCount
				})
			},
			// 收入统计
			incomeSelect() {
				this.$http({
					url: this.$http.adornUrl('statistical/statisticsIncomeMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.MoneyData = returnData
					}
				})
			},
			// 支付统计
			rechSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/payMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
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
			// 提现统计
			withdrawSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/statisticsCashMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.withdrawData = returnData
				})
			},
			selectTrigger() {
				this.rechargeSelect()
			},
			// 获取支付记录
			rechargeSelect() {
				if (this.endTime == '') {
					this.endTime = this.info2.stockDate2
				}
				if (this.startTime == '') {
					this.startTime = this.info.stockDate
				}
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRecharge'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': this.state,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'userName': this.userName,
						'phone': this.phone,
						'orderId': this.orderId,
						'type': this.typeT,


					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.rechargeData = returnData
					this.totalnum2 = returnData.totalCount
				})
			},
			// 线下转账
			batchXx(row) {
				if (row.state == 1) {
					this.$message({
						message: '已转账，请勿重复操作！',
						type: 'error',
						duration: 1500
					})
					return
				}
				this.$confirm(`确定线下转账?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('cash/outCash'),
						method: 'post',
						params: this.$http.adornParams({
							'cashOutIds': row.id
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '操作成功',
								type: 'warning'
							})
							this.dataSelect()
							return
						} else {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'error'
							})
						}
					})
				})
			},
			// 导出
			exportBtn() {
				var endTime = this.endTime
				if (this.endTime != '') {
					endTime = this.endTime + " 23:59:59"
				}
				this.$http({
					url: this.$http.adornUrl('cash/excelPayDetails'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						'zhifubaoName': this.zhifubaoName,
						'zhifubao': this.zhifubao,
						'classify': this.classify,
						'state': this.state1,
						'startTime': this.startTime,
						'endTime': endTime,
						'userType': this.userType,
					})
				}).then(({
					data
				}) => {
					let blob = new Blob([data], {
						type: 'application/vnd.ms-excel,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
					})
					if (window.navigator.msSaveOrOpenBlob) {
						navigator.msSaveBlob(blob)
					} else {
						let url = window.URL.createObjectURL(blob)
						let elink = document.createElement('a')
						elink.download = '财务列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 退款 弹框
			batchTk(row) {
				this.payDetailsId = row.id
				if(row.refundMoney){
					this.refundMoney = (Number(row.money)-Number(row.refundMoney)) 
				}else{
					this.refundMoney = (Number(row.money)) 
				}
				
				this.tkMoney = row.refundMoney
				this.form.content = row.money
				this.dialogFormVisibleTk = true
			},
			tuikuanNoticeTo() {
				if (Number(this.form.content) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入退款金额',
						type: 'error'
					})
					return
				}
				if(Number(this.form.content)<=0||Number(this.form.content)>Number(this.refundMoney)){
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '退款金额必须大于0或者不可高于'+Number(this.refundMoney),
						type: 'error'
					})
					return
				}
				if(Number(this.form.content)>(Number(this.refundMoney))){
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '退款金额不可高于'+(Number(this.refundMoney)),
						type: 'error'
					})
					return
				}
				this.$confirm(`确定退款?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('cash/refundMoney'),
						method: 'post',
						params: this.$http.adornParams({
							'payDetailsId': this.payDetailsId,
							'refundMoney': this.form.content,
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.dialogFormVisibleTk = false
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '操作成功',
								type: 'warning'
							})
							this.rechargeSelect()
							return
						} else {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'error'
							})
						}
					})
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.finance-list-page {
	overflow-x: hidden;
}

.finance-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.finance-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.finance-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.finance-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.finance-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.finance-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.finance-list-page__filter-input {
	width: 200px;
}

.finance-list-page__filter-select {
	width: 150px;
}

.finance-list-page__filter-date {
	width: 160px;
}

.finance-list-page__filter-date--wide {
	width: 200px;
}

.finance-list-page__filter-actions {
	display: inline-flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.finance-list-page__tips {
	margin-top: 12px;
	padding-top: 12px;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.finance-list-page__tip {
	margin: 0 0 6px;
	font-size: 12px;
	line-height: 1.5;
}

.finance-list-page__tip:last-child {
	margin-bottom: 0;
}

.finance-list-page__tip--danger {
	color: #f56c6c;
}

.finance-list-page__tip--warn {
	color: #e6a23c;
}

.finance-list-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.finance-list-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.finance-list-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.finance-list-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.finance-list-page__table-card,
.finance-list-page__stats-card {
	margin-bottom: 0;
	margin-top: 0;
}

.finance-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.finance-list-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.finance-list-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.finance-list-page__tag {
	color: var(--nf-brand, #ff3530);
}

.finance-list-page__action-btn {
	margin: 5px 0 0;
}

.finance-list-page__kpi-row {
	margin-bottom: 12px;
}

.finance-list-page__kpi-row:last-child {
	margin-bottom: 0;
}

.finance-list-page__kpi-card {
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

.finance-list-page__kpi-icon {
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

.finance-list-page__kpi-icon--info {
	background: #f0f5ff;
	color: #597ef7;
}

.finance-list-page__kpi-body {
	flex: 1;
	min-width: 0;
}

.finance-list-page__kpi-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	margin-bottom: 6px;
	line-height: 1.4;
}

.finance-list-page__kpi-value {
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-brand, #ff3530);
	line-height: 1.3;
}

.finance-list-page__kpi-value span {
	margin-right: 4px;
}

.finance-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.finance-list-page >>> .el-table td,
.finance-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.finance-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.finance-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.finance-list-page >>> .el-input__inner:focus,
.finance-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.finance-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.finance-list-page__filter-item {
		width: 100%;
	}

	.finance-list-page__filter-input,
	.finance-list-page__filter-select,
	.finance-list-page__filter-date,
	.finance-list-page__filter-date--wide {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.finance-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
