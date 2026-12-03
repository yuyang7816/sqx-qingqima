<template>
	<div class="order-center-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">订单管理</span>
			<h1 class="order-center-page__title">订单中心</h1>
			<p class="order-center-page__desc">查看全部订单明细，支持多条件筛选、导出及退款/结束/补费操作</p>
		</div>

		<div class="nf-filter-card">
			<div class="order-center-page__filter-header">筛选条件</div>
			<div class="order-center-page__filter-body">
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">手机号</span>
					<el-input
						class="order-center-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入手机号"
						v-model="ordersType"
					></el-input>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">用户昵称</span>
					<el-input
						class="order-center-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入用户昵称"
						v-model="userName"
					></el-input>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">台球桌名称</span>
					<el-input
						class="order-center-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入台球桌名称"
						v-model="ordersUserName"
					></el-input>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">状态</span>
					<el-select
						class="order-center-page__filter-select"
						v-model="status"
						placeholder="请选择状态"
						@change="animeDat(status)"
					>
						<el-option v-for="item in statesnum" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">支付方式</span>
					<el-select
						class="order-center-page__filter-select"
						v-model="orderTypeT"
						placeholder="请选择支付方式"
						@change="animeDat()"
					>
						<el-option v-for="item in typeNum" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">是否需要补费</span>
					<el-select
						class="order-center-page__filter-select"
						v-model="moneyT"
						placeholder="请选择"
						@change="animeDat()"
					>
						<el-option v-for="item in typeNum2" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">订单编号</span>
					<el-input
						class="order-center-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入订单编号"
						v-model="ordersNoT"
					></el-input>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">开始时间</span>
					<el-date-picker
						class="order-center-page__filter-date"
						v-model="startTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
					></el-date-picker>
				</div>
				<div class="order-center-page__filter-item">
					<span class="order-center-page__filter-label">截止时间</span>
					<el-date-picker
						class="order-center-page__filter-date"
						v-model="endTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择截止时间"
					></el-date-picker>
				</div>
				<div class="order-center-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button size="small" type="primary" icon="el-icon-download" @click="exportBtn">导出</el-button>
				</div>
			</div>
		</div>

		<div class="order-center-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="全部订单" name="first">
					<div class="nf-table-card order-center-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
				<el-table-column fixed prop="ordersId" label="编号" width="80">
				</el-table-column>
				<el-table-column fixed prop="tearoomName" label="台球馆" width="160">
				</el-table-column>
				<el-table-column fixed prop="tearoomTitleImage" label="台球馆图片">
					<template slot-scope="scope">
						<div v-if="scope.row.tearoomTitleImage">
							<span v-for="(item,index) in scope.row.tearoomTitleImage.split(',')">
								<el-popover placement="top-start" title="" trigger="hover" v-if="index==0">
									<img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt=""
										slot="reference">
									<img style="width: 300px; height: 300px" :src="item" alt="">
								</el-popover>
							</span>
						</div>
						<div v-else>暂无图片</div>
					</template>
				</el-table-column>
				<el-table-column fixed prop="goodsName" label="台球桌名称">
					<template slot-scope="scope">
						<span>{{scope.row.goodsName}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="ordersNo" label="订单号" width="200">
				</el-table-column>
				<el-table-column prop="ordersType" label="订单类型" width="100">
					<template slot-scope="scope">
						<span v-if="scope.row.ordersType==1">开台</span>
						<span v-else-if="scope.row.ordersType==2">-</span>
						<span v-else-if="scope.row.ordersType==3">预约</span>
						<span v-else>-</span>
					</template>
				</el-table-column>
				<el-table-column prop="nickname" label="用户昵称" width="120">
					<template slot-scope="scope">
						<span class="order-center-page__link"
							@click="updates(scope.row.userId)">{{scope.row.payUserName ? scope.row.payUserName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="payPhone" label="手机号" width="120">
				</el-table-column>
				<el-table-column prop="vip.vipName" label="会员等级" width="80">
				</el-table-column>
				<el-table-column prop="hourPrice" label="每小时价格">
					<template slot-scope="scope">
						<span class="order-center-page__price-info"
							v-if="scope.row.hourMoney">{{scope.row.hourMoney}}元</span>
						<span v-else>-</span>
					</template>
				</el-table-column>
				<el-table-column prop="price" label="小时数">
					<template slot-scope="scope">
						<span v-if="scope.row.productId">-</span>
						<span v-else>{{scope.row.hour}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="platformType" label="优惠券平台">
					<template slot-scope="scope">
						<span v-if="scope.row.platformType==1">美团</span>
						<span v-else-if="scope.row.platformType==2">抖音</span>
						<span v-else>-</span>
					</template>
				</el-table-column>
				<el-table-column prop="couponName" label="优惠券名称" width="120">
				</el-table-column>
				<el-table-column prop="couponMoney" label="优惠券金额">
					<template slot-scope="scope">
						<span class="order-center-page__money">{{scope.row.couponMoney?scope.row.couponMoney:'0' }}元</span>
					</template>
				</el-table-column>
				<el-table-column prop="vipMoney" label="会员优惠金额">
					<template slot-scope="scope">
						<span class="order-center-page__money">{{scope.row.vipMoney?scope.row.vipMoney:'0' }}元</span>
					</template>
				</el-table-column>
				<el-table-column prop="payMoney" label="支付金额">
					<template slot-scope="scope">
						<span class="order-center-page__money">{{scope.row.payMoney ?scope.row.payMoney:0}}元</span>
					</template>
				</el-table-column>
				<el-table-column prop="minuteNum" label="超出时间(分钟)">
				</el-table-column>
				<el-table-column prop="minuteMoney" label="超出费用">
				</el-table-column>
				<el-table-column prop="cashPledge" label="押金">
				</el-table-column>
				<el-table-column prop="shopMoney" label="商家总收益">
				</el-table-column>
				<el-table-column prop="sumMoney" label="补费金额">
					<template slot-scope="scope">
						<span class="order-center-page__money">{{scope.row.sumMoney?Math.abs(scope.row.sumMoney):'0' }}元</span>
					</template>
				</el-table-column>
				<!-- <el-table-column prop="zhiMoney" label="直属佣金">
					<template slot-scope="scope">
						<span style="color: #f56c6c;cursor: pointer;"
							@click="updates(scope.row.zhiUserId)">{{scope.row.zhiMoney?scope.row.zhiMoney:'0' }}元</span>
					</template>
				</el-table-column>
				<el-table-column prop="feiMoney" label="非直属佣金">
					<template slot-scope="scope">
						<span style="color: #f56c6c;cursor: pointer;"
							@click="updates(scope.row.feiUserId)">{{scope.row.feiMoney?scope.row.feiMoney:'0'}}元</span>
					</template>
				</el-table-column> -->
				<el-table-column prop="userRemark" label="订单备注" width="200">
				</el-table-column>
				<el-table-column prop="payWay" label="支付方式">
					<template slot-scope="scope">
						<span class="order-center-page__tag" v-if='scope.row.payWay == 1'>微信</span>
						<span class="order-center-page__tag" v-if='scope.row.payWay == 2'>支付宝</span>
						<span class="order-center-page__tag" v-if='scope.row.payWay == 3'>零钱</span>
					</template>
				</el-table-column>
				<el-table-column fixed="right" prop="status" label="订单状态">
					<template slot-scope="scope">
						<span class="order-center-page__status--active" v-if="scope.row.status === 1 ">待支付</span>
						<span class="order-center-page__status--active" v-if="scope.row.status === 2 ">待使用 </span>
						<span class="order-center-page__status--muted" v-if="scope.row.status === 3 ">使用中 </span>
						<span class="order-center-page__status--muted" v-if="scope.row.status === 4 ">已完成</span>
						<span class="order-center-page__status--muted" v-if="scope.row.status === 5 ">已取消</span>
						<span class="order-center-page__status--active" v-if="scope.row.status === 6 ">待评价</span>
						<span class="order-center-page__status--muted" v-if="scope.row.status === 7 ">待补费</span>
						<span class="order-center-page__status--muted" v-if="scope.row.status === 8 ">已失效</span>
					</template>
				</el-table-column>
				<el-table-column prop="sumMoney" label="是否需要补费" fixed="right">
					<template slot-scope="scope">
						<span class="order-center-page__money" v-if='scope.row.sumMoney>0'>否</span>
						<span class="order-center-page__status--success" v-else>是</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column prop="payTime" label="付款时间" width="160">
					<template slot-scope="scope">
						<span>{{scope.row.payTime ? scope.row.payTime : '未付款'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" fixed="right" label="操作" width="100">
					<template slot-scope="scope">
						<el-button size="mini"
							v-if="scope.row.status === 2||scope.row.status === 3||scope.row.status === 4" type="warning"
							style="margin:3px" :disabled="!isAuth('orderAdmin:refund')"
							@click="refundClick(scope.row)">退款
						</el-button>
						<el-button size="mini"
							v-if="scope.row.status === 3" type="primary"
							style="margin:3px" :disabled="!isAuth('orderAdmin:refund')"
							@click="jieshuClick(scope.row)">结束订单
						</el-button>
						<el-button size="mini"
							v-if="scope.row.status === 7" type="danger"
							style="margin:3px" :disabled="!isAuth('orderAdmin:refund')"
							@click="bufeiClick(scope.row)">完成补费
						</el-button>
						<el-button size="mini" type="primary" style="margin:3px"
							@click="vidoClick(scope.row)">视频列表
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="order-center-page__stats">
				本页累计支付统计：<strong>{{totalMoney.toFixed(2)}}</strong>元；
				押金统计：<strong>{{totalCashPledge.toFixed(2)}}</strong>元；
				超出费用统计：<strong>{{totalMinuteMoney.toFixed(2)}}</strong>元
			</div>
			<div class="order-center-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
					</div>
				</el-tab-pane>
			</el-tabs>
		</div>

		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisibleU" center width="80%">
			<div style="margin:2% 0;display: inline-block;">
				<span>手机号</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
					v-model="phone1"></el-input>&nbsp;&nbsp;
				<span>昵称</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
					v-model="nickName2"></el-input>&nbsp;&nbsp;
				<span>邀请人邀请码</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入邀请人邀请码"
					v-model="inviterCode"></el-input>
				<span>是否会员：</span>
				<el-select v-model="isVipT" style="width:150px;margin-left: 10px;" @change="userclick()">
					<el-option v-for="item in isVipType" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclose">
					重置
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoadingU" :data="userIds.list">
				<el-table-column prop="userId" width="80" label="编号">
				</el-table-column>
				<el-table-column prop="nickName" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column label="邀请人邀请码">
					<template slot-scope="scope">
						<span>{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="isVip" label="是否是会员">
					<template slot-scope="scope">
						<span v-if="scope.row.isVip==1">是</span>
						<span v-else>否</span>
					</template>
				</el-table-column>
				<!-- <el-table-column prop="createTime" label="创建时间">
				</el-table-column> -->
				<el-table-column label="操作" width="120">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="confirm(scope.row)">确定
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="sizeU" :current-page="pageU"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.totalPage">
				</el-pagination>
			</div>
		</el-dialog>
		<el-dialog title="续单" :visible.sync="dialogFormVisibleXd" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">续单日期：</span>
				<span>
					<el-date-picker style="width: 200px;" v-model="xudanTime" align="right" type="date"
						format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择日期" @change="xdDatas()">
					</el-date-picker>
				</span>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">结束时间：</span>
				<div style="display: inline-block;margin-left: 200px;">
					<el-radio-group v-model="times" size="mini">
						<el-radio v-for="(item,index) in timesList" :key="index" :label="item.roomTime" border
							style="margin: 5px;" :disabled="item.type==1">
							{{item.roomTime}}
						</el-radio>
					</el-radio-group>
				</div>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleXd = false">取 消</el-button>
				<el-button type="primary" @click="xudanNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="续单列表" :visible.sync="dialogFormVisibleXdL" center width="70%">
			<el-table v-loading="tableDataLoadingX" :data="xudanList">
				<el-table-column prop="id" label="编号" width="50"></el-table-column>
				<el-table-column prop="order_number" label="订单号">
				</el-table-column>
				<el-table-column prop="pay_order" label="支付单号">
				</el-table-column>
				<el-table-column prop="paymenttype" label="支付方式">
					<template slot-scope="scope">
						<span style="color: #ff3530;" v-if='scope.row.paymenttype === "alipay"'>支付宝</span>
						<span style="color: #ff3530;" v-if='scope.row.paymenttype ==="wechat"'>微信</span>
						<span style="color: #ff3530;" v-if='scope.row.paymenttype ==="lingqian"'>零钱</span>
					</template>
				</el-table-column>
				<el-table-column prop="payment" label="支付金额">
				</el-table-column>
				<el-table-column prop="start_time" label="续单开始时间">
				</el-table-column>
				<el-table-column prop="ending_time" label="续单结束时间">
				</el-table-column>
			</el-table>
		</el-dialog>
		<!-- 修改备注时间 -->
		<el-dialog title="修改备注时间" :visible.sync="dialogFormVisibleBz" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">开始时间：</span>
				<el-date-picker style="width: 50%;" v-model="startTime" align="right" type="datetime"
					format="yyyy-MM-dd HH:mm" value-format="yyyy-MM-dd HH:mm" placeholder="选择开始时间">
				</el-date-picker>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">结束时间：</span>
				<el-date-picker style="width: 50%;" v-model="endTime" align="right" type="datetime"
					format="yyyy-MM-dd HH:mm" value-format="yyyy-MM-dd HH:mm" placeholder="选择结束时间">
				</el-date-picker>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">备注：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入备注">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleBz = false">取 消</el-button>
				<el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="视频列表" :visible.sync="dialogFormVisibleVido" center width="80%">
			<div style="text-align: right;">
				<div style="position: relative;display: inline-block;margin: 3px;">
					<span>视频类型：</span>
					<el-select v-model="classifyT" style="width:150px;margin-left: 10px;" @change="vidoSx()">
						<el-option v-for="item in homeData1" :key="item.value" :label="item.name" :value="item.id">
						</el-option>
					</el-select>&nbsp;&nbsp;&nbsp;
				</div>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="vidoSx">
					刷新
				</el-button>
			</div>
			<div v-for="(item,index) in choicenData.records" :key="index" style="display: inline-block;width: 20%;padding: 10px;">
				<video style="width: 100%;height: auto;"  :src="item.videoUrl"
					type="audio/wav" controls="controls"></video>
				<div style="font-size: 12px;color: #666;display: inline-block;width: 60%;">编号：{{item.ordersVideoId}}</div>
				<div v-if="item.classify==1" style="display: inline-block;color: #13ce66;width: 37%;text-align: right;">原视频</div>
				<div v-if="item.classify==2" style="display: inline-block;color: #f56c6c;width: 37%;text-align: right;">剪辑视频</div>
				<div style="color: #999999;font-size: 10px;">视频时间：{{item.videoTime}}</div>
			</div>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeV" @current-change="handleCurrentChangeV"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="sizeF" :current-page="pageF"
					layout="total,sizes, prev, pager, next,jumper" :total="choicenData.total">
				</el-pagination>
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
				state: 2,
				status: '',
				userName: '',
				ordersUserName: '',
				type: '',
				id: '',
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '待支付'
					},
					{
						value: 2,
						label: '待使用'
					},
					{
						value: 3,
						label: '使用中'
					},
					{
						value: 4,
						label: '已完成'
					},
					{
						value: 5,
						label: '已取消'
					},
					{
						value: 6,
						label: '待评价'
					},
					{
						value: 7,
						label: '待补费'
					},
					// {
					// 	value: 8,
					// 	label: '已失效'
					// }
				],
				typeNum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '微信'
					},
					{
						value: 2,
						label: '支付宝'
					},
					{
						value: 3,
						label: '零钱'
					},
				],
				moneyT:'',
				typeNum2: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '是'
					},
					{
						value: 0,
						label: '否'
					},
				],
				form: {
					id: '',
					title: '',
					url: '',
					type: '',
					state: '',
					types: [{
							value: 'word',
							label: '文字'
						},
						{
							value: 'url',
							label: '链接'
						}
					],
				},
				phone: '',
				content: '',
				startTime: '',
				endTime: '',
				flag: '',
				flags: [{
						value: 1,
						label: '单个用户'
					},
					{
						value: 2,
						label: '全部用户'
					}
				],
				formLabelWidth: '200px',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible: false,
				tableData: [],
				totalMoney: 0,
				totalCashPledge:0,
				totalMinuteMoney:0,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				startTime: '',
				endTime: '',
				ordersType: '',
				ordersNoT: '',
				orderTypeT: '',
				// 新增订单数据
				dialogFormVisibleO: false,
				dialogFormVisibleU: false,
				tableDataLoadingU: false,

				nickName2: '',
				inviterCode: '',
				phone1: '',

				userIds: {}, //用户列表
				sizeU: 10,
				pageU: 1,

				dialogFormVisibleF: false,
				tableDataLoadingF: false,
				classify: '',
				classifyList: [{
						id: '',
						name: '全部'
					},
					{
						id: 1,
						name: '线上'
					},
					{
						id: 2,
						name: '线下'
					}
				],
				classifyIds: '',
				
				search: '',
				statusId: 0,
				statuss: [{
						id: '',
						title: '全部'
					},
					{
						id: 0,
						title: '进行中'
					},
					{
						id: 1,
						title: '待审核'
					},
					{
						id: 2,
						title: '已下架'
					},
					{
						id: 3,
						title: '拒绝'
					}
				],
				sizeF: 10,
				pageF: 1,
				choicenData: {},
				orderType: 1,
				ordersNo: '',

				fuwuName: '',
				orderNumber: 1,
				payMoney: 0,
				orderTakingMoney: 0,
				orderTakingId: '',
				remarks: '',
				isVip: '',
				userIdss: '',
				nickName1: '',
				isVipT: -1,
				isVipType: [{
						value: -1,
						label: '全部'
					},
					{
						value: 1,
						label: '是'
					},
					{
						value: 0,
						label: '否'
					},
				],

				dialogFormVisibleXd: false,
				times: '',
				is_busy: 0,
				timesList: [{
						roomTime: '00:00',
						type: 0
					}, {
						roomTime: '01:00',
						type: 0
					}, {
						roomTime: '02:00',
						type: 0
					}, {
						roomTime: '03:00',
						type: 0
					},
					{
						roomTime: '04:00',
						type: 0
					}, {
						roomTime: '05:00',
						type: 0
					}, {
						roomTime: '06:00',
						type: 0
					}, {
						roomTime: '07:00',
						type: 0
					},
					{
						roomTime: '08:00',
						type: 0
					}, {
						roomTime: '09:00',
						type: 0
					}, {
						roomTime: '10:00',
						type: 0
					}, {
						roomTime: '11:00',
						type: 0
					},
					{
						roomTime: '12:00',
						type: 0
					}, {
						roomTime: '13:00',
						type: 0
					}, {
						roomTime: '14:00',
						type: 0
					}, {
						roomTime: '15:00',
						type: 0
					},
					{
						roomTime: '16:00',
						type: 0
					}, {
						roomTime: '17:00',
						type: 0
					}, {
						roomTime: '18:00',
						type: 0
					}, {
						roomTime: '19:00',
						type: 0
					},
					{
						roomTime: '20:00',
						type: 0
					}, {
						roomTime: '21:00',
						type: 0
					}, {
						roomTime: '22:00',
						type: 0
					}, {
						roomTime: '23:00',
						type: 0
					},

				],
				xudanTime: '',
				year_time: '',
				orderId: '',
				end_time: '',
				xudanList: [],
				tableDataLoadingX: false,
				dialogFormVisibleXdL: false,
				dialogFormVisibleBz: false,
				dialogFormVisibleVido:false,
				classifyT:'',
				homeData1: [{
						id: '',
						name: '全部'
					},
					{
						id: 1,
						name: '原视频'
					},
					{
						id: 2,
						name: '剪辑视频'
					},
				],

			}
		},
		methods: {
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
			updataDetails(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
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
			handleSizeChange2(val) {
				this.sizeU = val
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.pageU = val
				this.userClass()
			},
			handleSizeChange1(val) {
				this.sizeF = val
				this.InformationSelect()
			},
			handleCurrentChange1(val) {
				this.pageF = val
				this.InformationSelect()
			},
			handleClick(tab, event) {
				if (tab._props.label == '全部订单') {
					this.page = 1
					this.limit = 10
					this.ordersType = 1
					this.orderTypeT = ''
					this.moneyT = ''
					this.dataSelect()
				}

			},
			// 消息推送
			magNotice() {
				this.dialogFormVisible2 = true
			},

			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.totalMoney = 0
				this.totalCashPledge = 0
				this.totalMinuteMoney = 0
				
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'payWay': this.orderTypeT,
						'payPhone': this.ordersType,
						'payUserName': this.userName,
						'goodsName': this.ordersUserName,
						'ordersNo': this.ordersNoT,
						'status': this.status,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'money':this.moneyT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.list) {
						if (data.data.list[i].payMoney) {
							this.totalMoney = this.totalMoney + data.data.list[i].payMoney
						}
						if (data.data.list[i].cashPledge) {
							this.totalCashPledge = this.totalCashPledge + data.data.list[i].cashPledge
						}
						if (data.data.list[i].minuteMoney) {
							this.totalMinuteMoney = this.totalMinuteMoney + data.data.list[i].minuteMoney
						}
						
					}
					let returnData = data.data;
					this.tableData = returnData

				})
			},
			// 详情跳转
			updates(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}

			},
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.userName = ''
				this.ordersType = ''
				this.ordersUserName = ''
				this.ordersNoT = ''
				this.status = ''
				this.orderTypeT = ''
				this.startTime = ''
				this.endTime = ''
				this.moneyT = ''
				this.dataSelect()
			},
			// select选择事件
			animeDat(state) {
				this.page = 1
				this.dataSelect()
			},
			// 删除订单
			deletes(row) {
				let delid = row.ordersId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`orders/deleteOrders?id=${delid}`),
						method: 'post',
						params: this.$http.adornData({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				})
			},
			cancelOrder(row, status) {
				let delid = row.ordersId
				let content = ''
				if (status == 2) {
					content = "确定完成此订单？"
				} else {
					content = "确定退款此订单？"
				}
				this.$confirm(content, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`orders/cancelOrder?id=${delid}&status=${status}`),
						method: 'get',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				})
			},
			// 导出
			exportBtn() {
				this.$http({
					url: this.$http.adornUrl('orders/excelOrders'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'payWay': this.orderTypeT,
						'payPhone': this.ordersType,
						'payUserName': this.userName,
						'goodsName': this.ordersUserName,
						'ordersNo': this.ordersNoT,
						'status': this.status,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'money':this.moneyT,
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
						elink.download = '订单列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 新增订单弹框
			orderAdd() {
				this.fuwuName = ''
				this.orderNumber = 1
				this.payMoney = 0
				this.orderTakingMoney = 0
				this.orderTakingId = ''
				this.remarks = ''
				this.isVip = ''
				this.userIdss = ''
				this.nickName1 = ''
				this.dialogFormVisibleO = true
			},
			// 获取用户列表弹框
			userselect() {
				this.phone1 = ''
				this.nickName2 = ''
				this.inviterCode = ''
				this.isVipT = -1
				this.isVip = ''
				this.pageU = 1
				this.dialogFormVisibleU = true

				this.userClass()
			},
			// 获取用户列表
			userClass() {

				this.tableDataLoadingU = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.sizeU,
						'member': this.isVipT,
						'userName': this.nickName2,
						'inviterCode': this.inviterCode,
						'startTime': '',
						'endTime': '',
						'isAuthentication': -1,
						'phone': this.phone1
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingU = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 查询用户列表
			userclick() {
				this.pageU = 1
				this.userClass()
			},
			// 重置用户列表数据
			userclose() {
				this.phone1 = ''
				this.nickName2 = ''
				this.inviterCode = ''
				this.isVipT = -1
				this.isVip = ''
				this.pageU = 1
				this.userClass()
			},
			// 确定用户
			confirm(row) {
				this.userIdss = row.userId
				this.nickName1 = row.userName
				if (row.isVip == 1) {
					this.isVip = 1
				} else {
					this.isVip = ''
				}
				this.orderNumber = 1
				this.payMoney = 0
				this.orderTakingMoney = 0
				this.orderTakingId = ''
				this.remarks = ''
				this.dialogFormVisibleU = false
			},
			// 服务弹框
			fuwuselect() {
				this.status = ''
				this.statusId = 0
				this.classify = ''
				this.search = ''
				this.classifyIds = ''
				this.pageF = 1
				this.homeSelect()
				this.InformationSelect()
				this.dialogFormVisibleF = true
			},
			// 获取游戏分类
			homeSelect() {
				this.$http({
					url: this.$http.adornUrl(`game/queryGame`),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.homeData1 = [{
						id: '',
						gameName: '全部'
					}]
					if (data.data) {
						for (var i in data.data) {
							this.homeData1.push(data.data[i])
							data.data[i].state = Number(data.data[i].state)
						}
					}
					this.homeData = data.data
				})
			},
			// 信息数据
			InformationSelect() {
				this.tableDataLoadingF = true
				this.$http({
					url: this.$http.adornUrl(`orderTaking/queryAllOrderTaking`),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageF,
						'limit': this.sizeF,
						'userName': this.search,
						'gameId': this.classifyIds,
						'status': this.statusId,
						'classify': this.classify,
						
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingF = false
					let returnData = data.data
					this.choicenData = returnData

				})
			},
			// 查询
			phoneSelect() {
				this.pageF = 1
				this.InformationSelect()
			},
			// 重置
			cleans2() {
				this.status = ''
				this.statusId = 0
				this.classify = ''
				this.search = ''
				this.classifyIds = ''
				this.pageF = 1
				this.InformationSelect()
			},
			// 选择服务
			choiCompile(row) {
				this.orderTakingId = row.id
				this.fuwuName = row.gameName + '/' + row.myLevel
				if (this.isVip == 1) {
					this.orderTakingMoney = row.memberMoney
					this.payMoney = row.memberMoney
				} else {
					this.orderTakingMoney = row.money
					this.payMoney = row.money
				}

				this.dialogFormVisibleF = false
			},
			// 修改数量
			orderNumberBtn() {
				if (this.orderNumber === '' || this.orderNumber == null) {

					this.$notify({
						title: '提示',
						duration: 1800,
						message: '数量不能为空',
						type: 'warning'
					});
					return
				}
				this.payMoney = Number(this.orderTakingMoney) * this.orderNumber
			},
			// 确认添加
			addmissionNoticeTo() {
				if (this.userIdss === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择下单人',
						type: 'warning'
					});
					return
				}
				if (this.orderTakingId === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择下单服务',
						type: 'warning'
					});
					return
				}
				if (this.orderNumber === '' || this.orderNumber == null) {

					this.$notify({
						title: '提示',
						duration: 1800,
						message: '数量不能为空',
						type: 'warning'
					});
					return
				}

				this.$http({
					url: this.$http.adornUrl('orders/insertOrders'),
					method: 'post',
					// params: this.$http.adornParams({
					data: this.$http.adornData({
						'orderTakingId': this.orderTakingId,
						'orderTakingMoney': this.orderTakingMoney,
						'userId': this.userIdss,
						'payMoney': this.payMoney,
						'remarks': this.remarks,
						'orderNumber': this.orderNumber,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '添加成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
								this.dialogFormVisibleO = false
							}
						})
					} else {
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
			// 详情
			orderDetails(id) {
				this.$router.push({
					path: '/orderDetails',
					query: {
						ordersNo: id
					}
				})
			},
			// 退款
			refundClick(row) {
				this.$confirm(`确定退款?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('orders/refundOrders'),
						method: 'post',
						params: this.$http.adornParams({
							'ordersNo': row.ordersNo
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '退款成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			// 结束订单
			jieshuClick(row){
				this.$confirm(`确定要结束订单?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('orders/shopCloseOrders'),
						method: 'post',
						params: this.$http.adornParams({
							'ordersId': row.ordersId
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
								type: 'error',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			// 续单弹框
			contactxd(row) {
				this.xudanTime = this.getNowTime()
				this.ordersId = row.goodsId
				this.orderId = row.ordersNo
				this.year_time = ''
				this.contactTime()
				this.dialogFormVisibleXd = true
			},
			// 获取续单时间  api/index/order/time_manage
			contactTime() {
				this.$http({
					url: this.$http.adornUrl('roomTime/selectRoomTimeByDate'),
					method: "get",
					params: this.$http.adornParams({
						'goodsId': this.ordersId,
						'date': this.xudanTime,
					}),
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.length > 0) {
							for (var i in data.data) {
								for (var j in this.timesList) {
									if (data.data[i].roomTime == this.timesList[j].roomTime) {
										this.timesList[j].type = 1
									}
								}
							}
						} else {
							this.timesList = [{
									roomTime: '00:00',
									type: 0
								}, {
									roomTime: '01:00',
									type: 0
								}, {
									roomTime: '02:00',
									type: 0
								}, {
									roomTime: '03:00',
									type: 0
								},
								{
									roomTime: '04:00',
									type: 0
								}, {
									roomTime: '05:00',
									type: 0
								}, {
									roomTime: '06:00',
									type: 0
								}, {
									roomTime: '07:00',
									type: 0
								},
								{
									roomTime: '08:00',
									type: 0
								}, {
									roomTime: '09:00',
									type: 0
								}, {
									roomTime: '10:00',
									type: 0
								}, {
									roomTime: '11:00',
									type: 0
								},
								{
									roomTime: '12:00',
									type: 0
								}, {
									roomTime: '13:00',
									type: 0
								}, {
									roomTime: '14:00',
									type: 0
								}, {
									roomTime: '15:00',
									type: 0
								},
								{
									roomTime: '16:00',
									type: 0
								}, {
									roomTime: '17:00',
									type: 0
								}, {
									roomTime: '18:00',
									type: 0
								}, {
									roomTime: '19:00',
									type: 0
								},
								{
									roomTime: '20:00',
									type: 0
								}, {
									roomTime: '21:00',
									type: 0
								}, {
									roomTime: '22:00',
									type: 0
								}, {
									roomTime: '23:00',
									type: 0
								},

							]
						}
						// this.timesList = data.data
						console.log('this.timesList', this.timesList)
					}

				});
			},
			// 选择续单日期
			xdDatas() {
				console.log('this.getNowTime()', this.getNowTime())
				console.log('this.xudanTime', this.xudanTime)
				if (this.xudanTime == this.getNowTime()) {
					this.year_time = ''
				} else {
					this.year_time = this.xudanTime
				}

				this.contactTime()
			},
			// 确认续单
			xudanNoticeTo() {
				// if (this.xudanTime == '' || this.xudanTime == this.getNowTime()) {
				// 	var times = this.xudanTime
				// } else {
				var times = this.xudanTime + ' ' + this.times
				// }
				this.$http({
					url: this.$http.adornUrl('orders/payAddOrders'),
					method: "post",
					params: this.$http.adornParams({
						'ordersNo': this.orderId,
						'endTime': times,
					}),
				}).then(({
					data
				}) => {

					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisibleXd = false
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'success',
							duration: 1500,
							onClose: () => {}
						})
					}

				});
			},
			// 续单列表
			orderXd(row) {
				this.xudanList = row.extend_time_list
				this.dialogFormVisibleXdL = true
			},
			// 修改备注、时间
			updateBz(row) {


				this.ordersId = row.ordersNo
				this.startTime = row.startTime
				this.endTime = row.endTime

				this.content = row.remark
				this.dialogFormVisibleBz = true
			},
			// 修改
			replyNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('orders/updateOrdersTime'),
					method: 'post',
					params: this.$http.adornParams({
						// data: this.$http.adornData({
						'ordersNo': this.ordersId,
						'startTime': this.startTime,
						'remark': this.content,
						'endTime': this.endTime,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
						this.dialogFormVisibleBz = false
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
			// 补费
			bufeiClick(row){
				
				this.$confirm('补费金额为：'+Math.abs(row.sumMoney)+',确定要补费?', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('orders/updateOrders'),
						method: 'post',
						// params: this.$http.adornParams({
						data: this.$http.adornData({
							'ordersId': row.ordersId,
							'status':4,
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
								type: 'error',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			// 视频列表弹框
			vidoClick(row){
				this.ordersId = row.ordersId
				this.pageF = 1
				this.classifyT = ''
				this.VideoSelect()
				this.dialogFormVisibleVido = true
			},
			// 视频列表弹框
			vidoSx(){
				this.pageF = 1
				
				this.VideoSelect()
			},
			VideoSelect() {
				this.tableDataLoadingF = true
				this.$http({
					url: this.$http.adornUrl('ordersVideo/selectOrdersVideoList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageF,
						'limit': this.sizeF,
						'userName': this.userName,
						'ordersId': this.ordersId,
						'classify': this.classifyT,
						// 'status': this.statusId,
						// 'classify': this.classify
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingF = false
					let returnData = data.data
					this.choicenData = returnData
			
				})
			},
			handleCurrentChangeV(val) {
				this.pageF = val;
				this.VideoSelect()
			},
			handleSizeChangeV(val) {
				this.sizeF = val
				this.VideoSelect()
			},

		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.order-center-page {
	overflow-x: hidden;
}

.order-center-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.order-center-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.order-center-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.order-center-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.order-center-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.order-center-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.order-center-page__filter-input {
	width: 200px;
}

.order-center-page__filter-select {
	width: 150px;
}

.order-center-page__filter-date {
	width: 160px;
}

.order-center-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.order-center-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.order-center-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.order-center-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.order-center-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.order-center-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.order-center-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.order-center-page__stats {
	margin-top: 12px;
	padding: 12px 16px;
	font-size: 14px;
	color: var(--nf-text-regular, #303133);
	background: var(--nf-brand-lite, #ffe7e6);
	border-radius: 6px;
	line-height: 1.5;
}

.order-center-page__stats strong {
	color: var(--nf-brand, #ff3530);
	font-weight: 600;
	font-size: 16px;
}

.order-center-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.order-center-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.order-center-page__tag {
	color: var(--nf-brand, #ff3530);
}

.order-center-page__money {
	color: #f56c6c;
}

.order-center-page__price-info {
	color: #597ef7;
}

.order-center-page__status--active {
	color: var(--nf-brand, #ff3530);
}

.order-center-page__status--muted {
	color: #999999;
}

.order-center-page__status--success {
	color: #13ce66;
}

.order-center-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.order-center-page >>> .el-table td,
.order-center-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.order-center-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.order-center-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.order-center-page >>> .el-input__inner:focus,
.order-center-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.order-center-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.order-center-page__filter-item {
		width: 100%;
	}

	.order-center-page__filter-input,
	.order-center-page__filter-select,
	.order-center-page__filter-date {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.order-center-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>