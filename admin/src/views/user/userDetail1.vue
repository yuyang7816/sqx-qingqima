<template>
	<div class="user-detail-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">用户管理</span>
			<h1 class="user-detail-page__title">用户详情</h1>
			<p class="user-detail-page__desc">查看与编辑用户基本信息、余额积分、订单及活动记录</p>
		</div>

		<div class="nf-filter-card">
			<div class="user-detail-page__filter-header">操作</div>
			<div class="user-detail-page__filter-body">
				<div class="user-detail-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回</el-button>
				</div>
			</div>
		</div>

		<div class="user-detail-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
			<el-tab-pane label="用户详情" name="first">
				<div class="nf-table-card user-detail-page__detail-card">
				<div class="detailtabel">
					<div class="table_main">
						<table>
							<tbody>
								<tr>
									<th>已邀请人数</th>
									<td>{{userEntity.count?userEntity.count:0}}人</td>
									<th>本月支付金额</th>
									<td>{{userEntity.consume ? `${userEntity.consume}元` : '0元'}}</td>
									<th>本月提现金额</th>
									<td class="border-rt">
										{{userEntity.income ? `${userEntity.income}元` : '0元'}}
									</td>
								</tr>
								<tr>
									</td>
									<th>用户余额</th>
									<td class="user-detail-page__money">
										{{userEntity.money ? `${userEntity.money}元` : '0元'}}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											class="user-detail-page__text-btn"
											@click="rechargenone(1)">修改金额
										</el-button>
									</td>
									<th>商家收益</th>
									<td>{{userEntity.shopMoney? userEntity.shopMoney+'元' : '0元'}}</td>
									
									<th>分销收益</th>
									<td class="border-rt">
										{{userEntity.inviteMoney}}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											class="user-detail-page__text-btn"
											@click="rechargenone(2)">修改金额
										</el-button>
									</td>
								</tr>
								<tr>
									<th>积分</th>
									<td>
										{{jifenData.integralNum ? jifenData.integralNum : '0'}}
											<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
												class="user-detail-page__text-btn"
												@click="ChangeuserUpdate(jifenData,7)">修改</el-button>
									</td>
									<th>微信名称</th>
									<td>{{tableData.userName}}
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											class="user-detail-page__text-btn"
											@click="ChangeuserUpdate(tableData,3)">修改</el-button>
									</td>
									<th>用户编号</th>
									<td class="border-rt">{{tableData.userId}}</td>
								</tr>
								<tr>
									<th>支付宝账号</th>
									<td>{{tableData.zhiFuBao ? tableData.zhiFuBao : '未绑定'}}</td>
									<th>支付宝姓名</th>
									<td>{{tableData.zhiFuBaoName ? tableData.zhiFuBaoName : '未绑定'}}</td>
									<th>用户状态</th>
									<td class="border-rt">
										<span v-if="tableData.status == '1'">正常</span>
										<span v-else class="user-detail-page__danger-text">禁用</span>
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											class="user-detail-page__text-btn"
											@click="stateChange(tableData.userId,tableData.status)">更改状态</el-button>
									</td>
								</tr>
								<tr>
									<th>创建时间</th>
									<td>{{tableData.createTime}}</td>
									<th>手机号</th>
									<td>{{tableData.phone ? tableData.phone : '未绑定'}}
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											class="user-detail-page__text-btn"
											@click="ChangeuserUpdate(tableData,4)">修改</el-button>
									</td>
									<th>图像</th>
									<td class="border-rt"><img
											:src="tableData.avatar ? tableData.avatar : 'https://www.gomyorder.cn/logo.png'"
											width="80" height="80" />
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											class="user-detail-page__text-btn"
											@click="ChangeuserUpdate(tableData,5)">修改</el-button>
									</td>
								</tr>
								<tr>
									<th>性别</th>
									<td>{{tableData.sex == 1 ? '男' : (tableData.sex == 2 ?'女' : '未知') }}</td>
									<th>邀请人邀请码</th>
									<td>
										<span class="user-detail-page__link"
											@click="colonelClick(tableData.inviterCode)">{{tableData.inviterCode}}</span>
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											class="user-detail-page__text-btn"
											@click="ChangeuserUpdate(tableData,6)">修改</el-button>
									</td>
									<th>邀请码</th>
									<td class="border-rt user-detail-page__brand-text">
										{{tableData.invitationCode ? tableData.invitationCode : '未绑定'}}
									</td>
								</tr>
								<tr>
									<th>app微信登录openid</th>
									<td>{{tableData.openId ? tableData.openId : '未授权'}}</td>
									<th>openId</th>
									<td>
										{{tableData.open_id ? tableData.open_id : '未绑定'}}
										<!-- <span v-if="!tableData.tearoomId || tableData.tearoomId ==0">普通用户</span>
										<span v-else>保洁</span>
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											class="user-detail-page__text-btn"
											@click="Changeuser(tableData.userId,tableData.isAuthentication)">修改用户</el-button> -->
									</td>
									<th>是否是推广用户</th>
									<td class="border-rt">
										{{tableData.isRate==1? '是' : '否'}}
									</td>
								</tr>
								<tr>
									<th>生日</th>
									<td>{{tableData.birthday ? tableData.birthday : '-'}}</td>
									<th>实名姓名</th>
									<td>{{userCertification.name}}
									</td>
									<th>身份证号</th>
									<td class="border-rt">
										{{userCertification.idNumber}}
									</td>
								</tr>
								<tr>
									<th>身份证正面</th>
									<td>
										<img v-if="userCertification.front" :src="userCertification.front" width="80" height="80" />
									</td>
									<th>身份证背面</th>
									<td>
										<img v-if="userCertification.back" :src="userCertification.back" width="80" height="80" />
									</td>
									<th>认证状态</th>
									<td class="border-rt">
										<span v-if="userCertification.status == 0">待审核</span>
										<span v-if="userCertification.status == 1">审核成功</span>
										<span v-if="userCertification.status == 2">已拒绝</span>
									</td>
								</tr>
								<tr>
									<th class="border-bt">渠道</th>
									<td class="border-bt">
										{{tableData.platform}}
										<!-- <span v-if="tableData.platform == 'weixin' ">公众号</span>
										<span v-if="tableData.platform == 'H5' ">网站</span>
										<span v-if="tableData.platform == 'app' ">APP</span>
										<span v-if="tableData.platform == 'mp' ">小程序</span>
										<span v-if="tableData.platform == 'web' ">网站</span>
										<span v-if="tableData.platform == '' ">未知</span> -->
									</td>
									<th class="border-bt">会员等级</th>
									<td class="border-bt">
										{{tableData.vipIndex?tableData.vipName:'普通用户'}}
										<el-button size="mini" class="user-detail-page__text-btn"
											:disabled="!isAuth('userList:update')"
											@click="updatesVip(tableData)">修改</el-button>
									</td>
									<th class="border-bt">次数</th>
									<td class="border-bt border-rt">
										{{tableData.createCount?tableData.createCount:0}}
										<el-button size="mini" class="user-detail-page__text-btn"
											:disabled="!isAuth('userList:update')"
											@click="ageChange(tableData.userId,tableData,5)">修改</el-button>
									</td>
									
								</tr>
							</tbody>
						</table>
					</div>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="用户消息" name="third">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="userData.list" stripe>
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="title" label="消息标题">
					</el-table-column>
					<el-table-column prop="content" label="消息内容">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="userData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="提现记录" name="sixth">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="withdrawData.list" stripe>
					<el-table-column fixed prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="zhifubao" label="支付宝账号">
						<template slot-scope="scope">
							<span style="color: #ff3530;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.zhifubao ? scope.row.zhifubao : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhifubaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{scope.row.zhifubaoName ? scope.row.zhifubaoName : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="classify" label="提现方式" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.classify == 1">支付宝</span>
							<span v-if="scope.row.classify == 2">微信小程序</span>
							<span v-if="scope.row.classify == 3">微信公众号</span>
						</template>
					</el-table-column>
					<el-table-column prop="money" label="提现金额" width="100">
					</el-table-column>
					<el-table-column prop="state" label="状态" width="100" fixed="right">
						<template slot-scope="scope">
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.state == 0">待转账</span>
							<span v-if="scope.row.state == 1">已转账</span>
							<span v-if="scope.row.state == -1">已退款</span>
						</template>
					</el-table-column>
					<el-table-column prop="refund" label="退款原因" width="220">
					</el-table-column>
					<el-table-column prop="createAt" label="申请时间" width="170">
					</el-table-column>
					<el-table-column prop="outAt" label="转账/退款时间" width="180">
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChange11" @current-change="handleCurrentChange11"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="withdrawData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="钱包明细" name="eighth">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="walletData.list" stripe>
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="title" label="标题"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="money" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="walletData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="商家收益明细" name="eighthShop">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="walletData.list" stripe>
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="title" label="标题"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="money" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeShop" @current-change="handleCurrentChangeShop"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="walletData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="分销收益明细" name="eighthS">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="walletData.list" stripe>
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="title" label="标题"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="money" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeSy" @current-change="handleCurrentChangeSy"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="walletData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="支付明细" name="ninth">
				<div class="nf-filter-card user-detail-page__tab-filter">
					<div class="user-detail-page__filter-body">
						<div class="user-detail-page__filter-item">
							<span class="user-detail-page__filter-label">开始时间</span>
							<el-date-picker class="user-detail-page__filter-date" v-model="startTime" align="right"
								type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
							</el-date-picker>
						</div>
						<div class="user-detail-page__filter-item">
							<span class="user-detail-page__filter-label">截止时间</span>
							<el-date-picker class="user-detail-page__filter-date" v-model="endTime" align="right"
								type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
							</el-date-picker>
						</div>
						<div class="user-detail-page__filter-actions">
							<el-button size="small" type="primary" icon="el-icon-search" @click="timeDate2">查询</el-button>
						</div>
					</div>
				</div>
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="rechargeData.list" stripe>
					<el-table-column prop="id" label="编号" width="50"></el-table-column>
					<el-table-column prop="orderId" label="支付订单号" width="200"></el-table-column>
					<el-table-column prop="money" label="支付金额"></el-table-column>
					<el-table-column prop="userId" label="会员编号"></el-table-column>
					<el-table-column label="分类">
						<template slot-scope="scope">
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.classify == 1">app微信</span>
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.classify == 2">微信公众号</span>
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.classify == 3">微信小程序</span>
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.classify == 4">支付宝</span>
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.classify == 5">系统充值</span>
						</template>
					</el-table-column>
					<el-table-column label="状态">
						<template slot-scope="scope">
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.state == 0">待支付</span>
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.state == 1">支付成功</span>
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.state == 2">支付失败</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="170">
					</el-table-column>
					<el-table-column prop="payTime" label="支付时间" width="170">
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChange3" @current-change="handleCurrentChange3"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="rechargeData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="积分明细" name="eighthJf">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="walletData.records" stripe>
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<!-- <el-table-column prop="title" label="标题"></el-table-column> -->
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="num" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.num }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.num }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeJf" @current-change="handleCurrentChangeJf"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="walletData.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的订单" name="myorder">
				<div class="nf-table-card user-detail-page__table-card">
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
					<el-table-column prop="orderType" label="订单类型" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.orderType==1">开台</span>
							<span v-else-if="scope.row.orderType==2">-</span>
							<span v-else-if="scope.row.orderType==3">预约</span>
							<span v-else>-</span>
						</template>
					</el-table-column>
					<el-table-column prop="hourPrice" label="每小时价格">
						<template slot-scope="scope">
							<span style="color: deepskyblue;"
								v-if="scope.row.tearoom">{{scope.row.tearoom.hourPrice}}元</span>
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
							<span style="color: #f56c6c;cursor: pointer;">{{scope.row.couponMoney?scope.row.couponMoney:'0' }}元</span>
						</template>
					</el-table-column>
					<el-table-column prop="vipMoney" label="会员优惠金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor: pointer;">{{scope.row.vipMoney?scope.row.vipMoney:'0' }}元</span>
						</template>
					</el-table-column>
					<el-table-column prop="payMoney" label="支付金额">
						<template slot-scope="scope">
							<span
								style="color: #f56c6c;cursor:pointer;">{{scope.row.payMoney ?scope.row.payMoney:0}}元</span>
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
					<el-table-column prop="payWay" label="支付方式">
						<template slot-scope="scope">
							<span style="color: #ff3530;" v-if='scope.row.payWay == 1'>微信</span>
							<span style="color: #ff3530;" v-if='scope.row.payWay == 2'>支付宝</span>
							<span style="color: #ff3530;" v-if='scope.row.payWay == 3'>零钱</span>
						</template>
					</el-table-column>
					<el-table-column fixed="right" prop="status" label="订单状态">
						<template slot-scope="scope">
							<span style="color: #ff3530;" v-if="scope.row.status === 1 ">待支付</span>
							<span style="color: #ff3530;" v-if="scope.row.status === 2 ">待使用 </span>
							<span style="color: #999999;" v-if="scope.row.status === 3 ">使用中 </span>
							<span style="color: #999999;" v-if="scope.row.status === 4 ">已完成</span>
							<span style="color: #999999;" v-if="scope.row.status === 5 ">已取消</span>
							<span style="color: #ff3530;" v-if="scope.row.status === 6 ">待评价</span>
							<span style="color: #999999;" v-if="scope.row.status === 7 ">已退款</span>
							<span style="color: #999999;" v-if="scope.row.status === 8 ">已失效</span>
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
							<el-button size="mini" type="primary" style="margin:3px"
								@click="vidoClick(scope.row)">视频列表
							</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeOr" @current-change="handleCurrentChangeOr"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的优惠券" name="youhuiquanJf">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="tableDataYhq.content" stripe>
					<el-table-column prop="couponId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="platformType" label="优惠券平台">
						<template slot-scope="scope">
							<span v-if="scope.row.platformType==1">美团</span>
							<span v-else-if="scope.row.platformType==2">抖音</span>
							<span v-else>-</span>
						</template>
					</el-table-column>
					<el-table-column prop="tearoom.tearoomName" label="台球馆名称">
					</el-table-column>
					<el-table-column prop="couponName" label="名称" width="150">
					</el-table-column>
					<el-table-column prop="hour" label="使用时长">
					</el-table-column>
					<el-table-column prop="minHour" label="最低使用时长(小时)">
					</el-table-column>
					<el-table-column prop="teamRule" label="使用规则">
					</el-table-column>
					<el-table-column prop="buyRule" label="购买须知">
					</el-table-column>
					<el-table-column label="状态">
						<template slot-scope="scope">
							<span style="color: #ff3530;" v-if="scope.row.status == 1">未使用</span>
							<span v-if="scope.row.status == 2">已使用</span>
							<span v-if="scope.row.status == 3">已过期</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="150">
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeYhq" @current-change="handleCurrentChangeYhq"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableDataYhq.totalElements">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="兑换记录" name="duihuanquan">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="tableDataYhq.list" stripe>
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称">
						<template slot-scope="scope">
							<span style="color: #13ce66;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.userName}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="image" label="用户头像">
						<template slot-scope="scope">
							<img v-if="scope.row.image" :src="scope.row.image" alt="" width="60" height="60">
						</template>
					</el-table-column>
					<el-table-column prop="type" label="平台">
						<template slot-scope="scope">
							<span v-if="scope.row.type==1">美团</span>
							<span v-if="scope.row.type==2">抖音</span>
							<span v-if="scope.row.type==3">大众点评</span>
						</template>
					</el-table-column>
					<el-table-column prop="content" label="兑换码">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间" width="160">
					</el-table-column>
					<!-- <el-table-column label="状态">
						<template slot-scope="scope">
							<span style="color: #ff3530;" v-if="scope.row.status == 1">未使用</span>
							<span v-if="scope.row.status == 2">已使用</span>
							<span v-if="scope.row.status == 3">已过期</span>
						</template>
					</el-table-column> -->
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeDhq" @current-change="handleCurrentChangeDhq"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableDataYhq.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="我的优惠卡" name="youhuika">
				<el-table v-loading="tableDataLoading" :data="tableData.list">
					<el-table-column fixed prop="cardId" label="编号" width="50">
					</el-table-column>
					<el-table-column prop="cardType" label="类型">
						<template slot-scope="scope">
							<div v-if="scope.row.cardType==1">月卡</div>
							<div v-if="scope.row.cardType==2">次卡</div>
						</template>
					</el-table-column>
					<el-table-column prop="cardName" label="名称">
					</el-table-column>
					<el-table-column prop="sumNum" label="总数量">
					</el-table-column>
					<el-table-column prop="num" label="剩余数量">
					</el-table-column>
					<el-table-column prop="status" label="服务项目">
						<template slot-scope="scope">
							<div v-if="scope.row.orderTakingList">
								<span v-for="(item,index) in scope.row.orderTakingList" :key="index">
									{{item?item.myLevel:''}};
								</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间">
					</el-table-column>
					<el-table-column prop="status" label="状态">
						<template slot-scope="scope">
							<div v-if="scope.row.status==1">正常</div>
							<div v-if="scope.row.status==2">已使用</div>
							<div v-if="scope.row.status==3">已过期</div>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeYhk" @current-change="handleCurrentChangeYhk"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<el-tab-pane label="团队成员" name="fenxiaoshouyi">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="tableDatamin" stripe>
					<el-table-column fixed prop="userId" label="编号" align="center" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="昵称">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" @click="updates(scope.row.userId)">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column label="图像">
						<template slot-scope="scope">
							<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
								height="40">
							<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
						</template>
					</el-table-column>
					<el-table-column prop="money" label="收益">
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeTd" @current-change="handleCurrentChangeTd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="totalnum">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- 我的圈子 -->
			<!-- <el-tab-pane label="我的圈子" name="quanzi">
				<el-table v-loading="tableDataLoading" :data="tableDataQz.list">
					<el-table-column prop="circleId" fixed="left" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="circleName" fixed label="圈子标题">
					</el-table-column>
					<el-table-column prop="circleImg" label="圈子图片">
						<template slot-scope="scope">
							<div v-if="scope.row.circleImg">
								<div v-for="(item,index) in scope.row.circleImg.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="circleDesc" label="圈子描述" width="300">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">{{scope.row.circleDesc}}</div>
								<div style="width: 300px;">{{scope.row.circleDesc}}</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="virtualPeopleCount" label="虚拟假如的人数">
					</el-table-column>
					<el-table-column prop="joinPeopleCount" label="加入的人数">
					</el-table-column>
			
					<el-table-column prop="contentCount" label="内容数量"></el-table-column>
					<el-table-column prop="createTime" label="创建时间">
					</el-table-column>
					<el-table-column label="圈子类型" fixed="right">
						<template slot-scope="scope">
							<span v-if="scope.row.circleType==1" style="color:#13ce66">公开</span>
							<span v-if="scope.row.circleType==2" style="color:#ff4949">私密</span>
						</template>
					</el-table-column>
					<el-table-column label="状态" fixed="right">
						<template slot-scope="scope">
							<span v-if="scope.row.circleStatus==1" style="color:#13ce66">正常</span>
							<span v-if="scope.row.circleStatus==2" style="color:#ff4949">已封禁</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeQz" @current-change="handleCurrentChangeQz"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableDataQz.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<el-tab-pane label="我的活动" name="huodong">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="liwuData.list" stripe>
					<el-table-column prop="activityId" label="编号" width="80" fixed="left">
					</el-table-column>
					<el-table-column prop="activityPhone" label="联系电话" width="100">
					</el-table-column>
					<el-table-column prop="activityType" label="活动分类">
						<template slot-scope="scope">
							<div v-if="scope.row.activityType==1">猫鼠游戏</div>
							<div v-if="scope.row.activityType==2">其他活动</div>
						</template>
					</el-table-column>
					<el-table-column prop="gameName" label="活动类型">
					</el-table-column>
					<el-table-column prop="activityName" label="活动名称" width="150">
					</el-table-column>
					<el-table-column prop="activityImg" label="主图" width="200">
						<template slot-scope="scope">
							<div v-if="scope.row.activityImg">
								<div v-for="(item,index) in scope.row.activityImg.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="activityDetailsImg" label="展示图" width="200">
						<template slot-scope="scope">
							<div v-if="scope.row.activityDetailsImg">
								<div v-for="(item,index) in scope.row.activityDetailsImg.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="activityContent" label="活动规则" width="250">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">{{scope.row.activityContent}}</div>
								<div style="width: 300px;">{{scope.row.activityContent}}</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="activityDetails" label="玩家须知" width="250">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">{{scope.row.activityDetails}}</div>
								<div style="width: 300px;">{{scope.row.activityDetails}}</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="activityDate" label="活动日期" width="100">
					</el-table-column>
					<el-table-column prop="activityProvince" label="活动地点" width="200">
						<template slot-scope="scope">
							<span>{{scope.row.activityProvince}}{{scope.row.activityCity}}{{scope.row.activityDistrict}}{{scope.row.activityAddress}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="activityLongitude" label="活动地点经纬度" width="180">
						<template slot-scope="scope">
							<div>经度：{{scope.row.activityLongitude}}</div>
							<div>纬度：{{scope.row.activityLatitude}}</div>
						</template>
					</el-table-column>
					<el-table-column prop="isSex" label="是否限制男女">
						<template slot-scope="scope">
							<div v-if="scope.row.isSex==1">小哥哥</div>
							<div v-else-if="scope.row.isSex==2">小姐姐</div>
							<div v-else>不限制</div>
						</template>
					</el-table-column>
					<el-table-column prop="giftMouseNum" label="活动人数" width="160">
						<template slot-scope="scope">
							<div v-if="scope.row.isSex==1">
								<div>小哥哥人数：{{scope.row.activityMan}}</div>
							</div>
							<div v-else-if="scope.row.isSex==2">
								<div>小姐姐人数：{{scope.row.activityGirl}}</div>
							</div>
							<div v-else>
								<div>总人数：{{scope.row.activityGirl}}</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="activityEndDate" label="报名截止时间" width="160">
					</el-table-column>
					<el-table-column prop="price" label="报名费">
					</el-table-column>
					<el-table-column prop="status" label="状态" width="100" fixed='right'>
						<template slot-scope="scope">
							<span style="color: #ff3530;" v-if="scope.row.status === 1 ">报名中</span>
							<span style="color: #13ce66;" v-if="scope.row.status === 2 ">进行中</span>
							<span style="color: #ff4949;" v-if="scope.row.status === 3 ">已结束</span>
							<span style="color: #999;" v-if="scope.row.status === 5 ">已取消</span>
							<span style="color: orange;" v-if="scope.row.status === 6 ">待开始</span>
							<span style="color: #ff4949;" v-if="scope.row.status === 7 ">待审核</span>
							<span style="color: #999;" v-if="scope.row.status === 8 ">已拒绝</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180">
					</el-table-column>
					<el-table-column label="操作" prop="id" width="140" fixed='right' align="center">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" style="margin: 3px;" plain
								@click="shenhe( scope.row)">报名列表</el-button>
							<el-button size="mini" type="warning" style="margin: 3px;" plain
								@click="qiandao( scope.row)">签到列表</el-button>
							<el-button size="mini" type="warning" style="margin: 3px;"
								@click="xiangce( scope.row)">活动相册</el-button>
							<el-button size="mini" type="primary" style="margin: 3px;" plain
								v-if="scope.row.status === 3 && scope.row.activityType==1"
								@click="zuiqiang(scope.row)">最强数据</el-button>
							<el-button size="mini" type="primary" @click="complainDetailsH(scope.row)"
								style="margin: 3px;">聊天内容
							</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeLw" @current-change="handleCurrentChangeLw"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="liwuData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- 我的报名 -->
			<el-tab-pane label="我的报名" name="yuewanjilu">
				<div class="nf-table-card user-detail-page__table-card">
				<el-table v-loading="tableDataLoading" :data="yuewanData.list" stripe>
					<el-table-column prop="activityApplyId" label="编号" width="80" fixed="left">
					</el-table-column>
					<el-table-column prop="userName" label="发布用户">
						<template slot-scope="scope">
							　<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.activity"
								@click="updates1(scope.row.userId)">
								{{scope.row.activity.userEntity? scope.row.activity.userEntity.userName : '未绑定'}}
							</span>
						</template>
					</el-table-column>
					<el-table-column prop="activity.activityPhone" label="联系电话">
					</el-table-column>
					<el-table-column prop="activity.activityName" label="活动名称">
					</el-table-column>
					<el-table-column prop="activity.activityCity" label="活动城市">
					</el-table-column>
					<el-table-column prop="activity.activityDate" label="活动时间">
					</el-table-column>
					<el-table-column prop="phone" label="性别">
						<template slot-scope="scope">
							<span>{{scope.row.sex==1 ? '男' : '女'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="role" label="角色">
						<template slot-scope="scope">
							<span v-if="scope.row.role==1">猫</span>
							<span v-else-if="scope.row.role==2">老鼠</span>
							<span v-else>未分配角色</span>
						</template>
					</el-table-column>
					<el-table-column prop="ordersNo" label="订单号">
					</el-table-column>
					<el-table-column prop="runDistances" label="运动距离">
					</el-table-column>
					<el-table-column prop="reviveNum" label="复活次数">
					</el-table-column>
					<el-table-column prop="payMoney" label="支付金额">
						<template slot-scope="scope">
							　<span style="color: red;cursor: pointer;"
								@click="updatesvideo(scope.row.payMoney)">{{scope.row.payMoney?scope.row.payMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="nickName" label="一级佣金">
						<template slot-scope="scope">
							　<span style="color: red;cursor: pointer;"
								@click="updatesvideo(scope.row.zhiUserId)">{{scope.row.zhiMoney?scope.row.zhiMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiUserName" label="一级用户昵称">
						<template slot-scope="scope">
							　<span style="color: #13ce66;cursor: pointer;"
								@click="updatesvideo(scope.row.zhiUserId)">{{scope.row.zhiUserName?scope.row.zhiUserName:'-'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="nickName" label="二级佣金">
						<template slot-scope="scope">
							　<span style="color: red;cursor: pointer;"
								@click="updatesvideo(scope.row.feiUserId)">{{scope.row.feiMoney?scope.row.feiMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="feiUserName" label="二级用户昵称">
						<template slot-scope="scope">
							　<span style="color: #13ce66;cursor: pointer;"
								@click="updatesvideo(scope.row.zhiUserId)">{{scope.row.feiUserName?scope.row.feiUserName:'-'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="pingMoney" label="平台佣金">
						<template slot-scope="scope">
							　<span
								style="color: red;cursor: pointer;">{{scope.row.pingMoney?scope.row.pingMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间">
					</el-table-column>
					<el-table-column label="状态" width="120">
						<template slot-scope="scope">
							<span v-if="scope.row.status==1" style="color: #f56c6c;">已报名</span>
							<span v-if="scope.row.status==2" style="color: #ff3530;">游戏中</span>
							<span v-if="scope.row.status==3" style="color: #f56c6c;">已结束</span>
							<span v-if="scope.row.status==4" style="color: chocolate;">已签到</span>
							<span v-if="scope.row.status==5" style="color: #999;">已取消</span>
						</template>
					</el-table-column>
				</el-table>
				<div class="user-detail-page__pagination">
					<el-pagination @size-change="handleSizeChangeYw" @current-change="handleCurrentChangeYw"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="yuewanData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- 修改金额 -->
			<el-dialog title="修改金额" :visible.sync="dialogFormVisible1" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入金额"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible1 = false">取 消</el-button>
					<el-button type="primary" v-if="tableDataLoadingje" v-loading="tableDataLoadingje">确 定</el-button>
					<el-button type="primary" @click="StairNoticeTo1()" v-if="!tableDataLoadingje">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改用户身份 -->
			<el-dialog title="修改身份" :visible.sync="dialogFormVisibleuser" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="typeuser">
						<el-radio :label="1">用户人员</el-radio>
						<el-radio :label="3">保洁人员</el-radio>
					</el-radio-group>
				</div>
				<div v-if="typeuser==3">
					<div style="margin:2% 0;display: inline-block;">
						<span>台球馆名称：</span>
						<el-input style="width: 150px;" @keydown.enter.native="selectchaguan" clearable
							placeholder="请输入台球馆名称" v-model="titleqqq"></el-input>
					</div>
					<el-table :data="tableDataqqq.list">
						<el-table-column fixed="left" prop="tearoomId" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="tearoomName" fixed="left" label="台球馆名称" width="120">
						</el-table-column>
						<el-table-column prop="tearoomTitleImage" label="台球馆logo">
							<template slot-scope="scope">
								<span v-if="scope.row.tearoomTitleImage == null">暂无图片</span>
								<img v-else :src="scope.row.tearoomTitleImage" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="tearoomCoverImage" label="台球馆轮播图" width="200">
							<template slot-scope="scope">
								<div v-if="scope.row.tearoomCoverImage">
									<span v-for="(item,index) in scope.row.tearoomCoverImage.split(',')">
										<el-popover placement="top-start" title="" trigger="hover">
											<img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt=""
												slot="reference">
											<img style="width: 300px; height: 300px" :src="item" alt="">
										</el-popover>
									</span>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="startTime" label="营业时间" width="100">
							<template slot-scope="scope">
								<div>{{scope.row.startTime}}--{{scope.row.endTime}}</div>
							</template>
						</el-table-column>
						<el-table-column prop="score" label="台球馆评分">
						</el-table-column>
						<el-table-column prop="status" fixed="right" label="状态" width="80">
							<template slot-scope="scope">
								<span style="color: #13ce66;" v-if="scope.row.status == 1">正常</span>
								<span style="color: #F56C6C;" v-if="scope.row.status == 2">打烊</span>
								<span style="color: #ff3530;" v-if="scope.row.status == 3">今日已满</span>
							</template>
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160">
						</el-table-column>
						<el-table-column fixed='right' label="操作" width="120">
							<template slot-scope="scope">
								<el-button size="mini" type="primary" :disabled="btnisShow"
									v-if="store_idT!=scope.row.store_id" @click="addbaojie(scope.row.tearoomId)">添加
								</el-button>
							</template>
						</el-table-column>
					</el-table>
				</div>
				<div slot="footer" class="dialog-footer" v-if="typeuser!=3">
					<el-button @click="dialogFormVisibleuser = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo1user()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改信息 -->
			<el-dialog title="修改信息" :visible.sync="dialogFormVisibleXx" center>
				<div style="margin-bottom: 10px;" v-if="typeT==1">
					<span style="width: 200px;display: inline-block;text-align: right;">一级佣金：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入一级佣金"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==2">
					<span style="width: 200px;display: inline-block;text-align: right;">二级佣金：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入二级佣金"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==3">
					<span style="width: 200px;display: inline-block;text-align: right;">用户昵称：</span>
					<el-input style="width:50%;" v-model="money" :controls="false" placeholder="请输入用户昵称"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==4">
					<span style="width: 200px;display: inline-block;text-align: right;">手机号：</span>
					<el-input style="width:50%;" v-model="money" :controls="false" placeholder="请输入手机号"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==5">
					<span style="width: 200px;display: inline-block;text-align: right;">头像：</span>
					<el-upload class="avatar-uploader" v-model="money" style="display: inline-block;"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess1">
						<img v-if="money" :src="money" class="avatar"
							style="border-radius: 6px;width:148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==6">
					<span style="width: 200px;display: inline-block;text-align: right;">邀请人邀请码：</span>
					<el-input style="width:50%;" v-model="money" :controls="false" placeholder="请输入邀请人邀请码"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==7">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==7">
					<span style="width: 200px;display: inline-block;text-align: right;">积分：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入积分"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleXx = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeToXx()">确 定</el-button>
				</div>
			</el-dialog>
			<el-dialog :title="titles" :visible.sync="dialogFormVisible2" center>
				
				<div style="margin-bottom: 10px;" v-if="titles=='次数'||titles=='门票'">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;" v-if="titles=='次数'">
					<span style="width: 200px;display: inline-block;text-align: right;">次数：</span>
					<el-input style="width:50%;" v-model="age" :controls="false" :placeholder="titles"></el-input>
				</div>
				
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible2 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo4()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 报名列表 -->
			<el-dialog title="报名列表" :visible.sync="dialogFormVisibleBm" center width="80%">
				<el-table width="780px" v-loading="tableDataLoading4" :data="baomingData.list">
					<el-table-column label="编号" prop="activityApplyId" width="80">
					</el-table-column>
					<el-table-column prop="nickName" label="昵称">
						<template slot-scope="scope">
							<span
								v-if="scope.row.activity">{{scope.row.activity.userEntity? scope.row.activity.userEntity.userName : '未绑定'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
						<template slot-scope="scope">
							<span
								v-if="scope.row.activity">{{scope.row.activity.userEntity? scope.row.activity.userEntity.phone : '未绑定'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="性别">
						<template slot-scope="scope">
							<span>{{scope.row.sex==1 ? '男' : '女'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="role" label="角色">
						<template slot-scope="scope">
							<span v-if="scope.row.role==1">猫</span>
							<span v-else-if="scope.row.role==2">老鼠</span>
							<span v-else>未分配角色</span>
						</template>
					</el-table-column>
					<el-table-column prop="ordersNo" label="订单号">
					</el-table-column>
					<el-table-column prop="payMoney" label="支付金额">
						<template slot-scope="scope">
							　<span style="color: red;cursor: pointer;"
								@click="updatesvideo(scope.row.payMoney)">{{scope.row.payMoney?scope.row.payMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="nickName" label="一级佣金">
						<template slot-scope="scope">
							　<span style="color: red;cursor: pointer;"
								@click="updatesvideo(scope.row.zhiUserId)">{{scope.row.zhiMoney?scope.row.zhiMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiUserName" label="一级用户昵称">
						<template slot-scope="scope">
							　<span style="color: #13ce66;cursor: pointer;"
								@click="updatesvideo(scope.row.zhiUserId)">{{scope.row.zhiUserName?scope.row.zhiUserName:'-'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="nickName" label="二级佣金">
						<template slot-scope="scope">
							　<span style="color: red;cursor: pointer;"
								@click="updatesvideo(scope.row.feiUserId)">{{scope.row.feiMoney?scope.row.feiMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="feiUserName" label="二级用户昵称">
						<template slot-scope="scope">
							　<span style="color: #13ce66;cursor: pointer;"
								@click="updatesvideo(scope.row.zhiUserId)">{{scope.row.feiUserName?scope.row.feiUserName:'-'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="pingMoney" label="平台佣金">
						<template slot-scope="scope">
							　<span
								style="color: red;cursor: pointer;">{{scope.row.pingMoney?scope.row.pingMoney:'0'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间">
					</el-table-column>
					<el-table-column prop="runDistances" label="运动距离">
					</el-table-column>
					<el-table-column prop="reviveNum" label="复活次数">
					</el-table-column>
					<el-table-column label="状态" width="120">
						<template slot-scope="scope">
							<span v-if="scope.row.status==1" style="color: #f56c6c;">已报名</span>
							<span v-if="scope.row.status==2" style="color: #ff3530;">游戏中</span>
							<span v-if="scope.row.status==3" style="color: #f56c6c;">已结束</span>
							<span v-if="scope.row.status==4" style="color: chocolate;">已签到</span>
							<span v-if="scope.row.status==5" style="color: #999;">已取消</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeBm" @current-change="handleCurrentChangeBm"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
						layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 签到列表 -->
			<el-dialog title="签到列表" :visible.sync="dialogFormVisibleQd" center width="80%">
				<el-table v-loading="tableDataLoading" :data="baomingData.records">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="签到用户">
						<template slot-scope="scope">
							　<span v-if="scope.row.userName" style="color: #ff3530;cursor: pointer;"
								@click="updates1(scope.row.userId)">
								{{scope.row.userName? scope.row.userName : '未绑定'}}
							</span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
					</el-table-column>
					<el-table-column prop="title" label="活动名称">
					</el-table-column>
					<el-table-column prop="createAt" label="签到时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeQd" @current-change="handleCurrentChangeQd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
						layout="total,sizes, prev, pager, next,jumper" :total="baomingData.total">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 活动相册  -->
			<el-dialog title="活动相册" :visible.sync="dialogFormVisibleXc" center width="80%">
				<el-table v-loading="tableDataLoadingB" :data="baomingData.list">
					<el-table-column prop="activityPhotoId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="上传用户" width="120">
						<template slot-scope="scope">
							　<span v-if="scope.row.userName" style="color: #ff3530;cursor: pointer;"
								@click="updates1(scope.row.userId)">
								{{scope.row.userName? scope.row.userName : '未绑定'}}
							</span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号" width="120">
					</el-table-column>
					<el-table-column prop="photo" label="上传图片">
						<template slot-scope="scope">
							<div v-if="scope.row.photo">
								<div v-for="(item,index) in scope.row.photo.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="上传时间" width="160">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeXc" @current-change="handleCurrentChangeXc"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
						layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
					</el-pagination>
				</div>
			</el-dialog>
			<el-dialog title="视频列表" :visible.sync="dialogFormVisibleVido" center width="80%">
				<div style="text-align: right;">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="vidoSx">
						刷新
					</el-button>
				</div>
				<div v-for="(item,index) in choicenData.records" :key="index" style="display: inline-block;width: 20%;padding: 10px;">
					<video style="width: 100%;height: auto;"  :src="item.videoUrl"
						type="audio/wav" controls="controls"></video>
					<div style="font-size: 12px;color: #666;">编号：{{item.ordersVideoId}}</div>
					<div style="color: #999999;font-size: 10px;">视频时间：{{item.videoTime}}</div>
				</div>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeV" @current-change="handleCurrentChangeV"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="sizeF" :current-page="pageF"
						layout="total,sizes, prev, pager, next,jumper" :total="choicenData.total">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 修改会员 -->
			<el-dialog title="修改会员" :visible.sync="dialogFormVisible3" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">会员等级：</span>
					<el-select v-model="vipIndex" style="width:200px;margin-left: 10px;">
						<el-option v-for="(item,index) in tableDataVip" :key="index" :value="item.vipIndex" :label="item.vipName">
							<!-- 等级{{item.vipIndex}}:{{item.vipName}} -->
						</el-option>
					</el-select>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible3 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo3()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tabs>
		</div>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				btnisShow: false,
				store_id: '',
				store_idT: '',
				tableDataqqq: [],
				openValue: 1,
				closeValue: 2,
				state: 1,
				size: 10,
				limit: 10,
				page: 1,
				userId: '',
				phone: '',
				totalnum: 0,
				startTime: '',
				endTime: '',
				flag: 1,
				content: '',
				title: '',
				status: 0,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				tableData: {},
				userCertification:{},
				userData: [],
				tableDatamin: [],
				withdrawData: [],
				integralData: [],
				walletData: [],
				rechargeData: [],
				DiscussData: [],
				activeName: 'first',
				tableDataLoading: true,
				dialogFormVisible1: false,
				dialogFormVisibleuser: false,
				typeuser: '',
				relationId: '',
				type: '',
				money: '',
				useryonghuid: '',
				titleqqq: '',
				tableDataYhq: {},
				typeT: 1,
				dialogFormVisibleXx: false,
				userEntity: {},
				states: 4,
				classify: 1,
				statusmain: [{
						value: 1,
						label: '一级'
					},
					{
						value: 2,
						label: '二级'
					},
				],
				tableDataLoadingje: false,
				kamiData: {},
				indexType: 1,
				jifenData:{},
				dialogFormVisible2: false,
				titles: '',
				age:'',
				liwuData: {},
				tableDataQz:{},
				yuewanData:{},
				baomingData:{},
				
				activityId:'',
				limitB: 10,
				pageB: 1,
				dialogFormVisibleQd:false,
				dialogFormVisibleXc:false,
				// handleSizeChangeBm:false,
				dialogFormVisibleBm:false,
				tableDataLoading4:false,
				tableDataLoadingB:false,
				dialogFormVisibleVido:false,
				choicenData:{},
				ordersId:'',
				pageF:1,
				sizeF:10,    
				dialogFormVisible3:false,
				tableDataVip:[],
				vipIndex:'',
				
			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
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
			// 状态
			change(val, id) {
				this.$http({
					url: this.$http.adornUrl(`user/updateState/${id}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.teamSelect()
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
			},
			// 删除评论
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('comment/deleteComment'),
						method: 'post',
						params: this.$http.adornParams({
							'id': row.commentId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.userDiscuss()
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
				}).catch(() => {})
			},
			// 团长跳转详情页
			colonelClick(relationId) {
				this.$http({
					url: this.$http.adornUrl('user/selectUserByInvitationCode'),
					method: 'get',
					params: this.$http.adornParams({
						'invitationCode': relationId,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					let id = returnData.userEntity.userId
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: id
						}
					})
					this.dataSelect()
				})
			},
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			// tabs切换
			handleClick(tab, event) {
				if (tab._props.label == '用户详情') {
					this.dataSelect()
				}
				if (tab._props.label == '团队成员') {
					this.teamSelect()
				}
				if (tab._props.label == '用户消息') {
					this.states = 5
					this.userSelect1()
				}
				if (tab._props.label == '订单消息') {
					this.states = 4
					this.userSelect2()
				}
				if (tab._props.label == '消息推送') {
					this.userSelect4()
				}
				if (tab._props.label == '提现记录') {
					this.withdrawSelect()
				}
				if (tab._props.label == '我的积分') {
					this.integralSelect()
				}
				if (tab._props.label == '钱包明细') {
					this.walletSelect()
				}
				if (tab._props.label == '商家收益明细') {
					this.walletSelectShop()
				}

				if (tab._props.label == '分销收益明细') {
					this.walletSelectS()
				}

				if (tab._props.label == '支付明细') {
					this.rechargeSelect()
				}
				if (tab._props.label == '积分明细') {
					this.walletSelectJf()
				}
				
				if (tab._props.label == '用户评价') {
					this.userDiscuss()
				}
				if (tab._props.label == '我的团购券') {
					this.typeT = 1
					this.dataSelectYhq()
				}
				if (tab._props.label == '我的优惠券') {
					this.typeT = 2
					this.dataSelectYhq()
				}
				if (tab._props.label == '我的新人券') {
					this.typeT = 3
					this.dataSelectYhq()
				}
				if (tab._props.label == '兑换记录') {
					this.dataSelectDhq()
				}
				if (tab._props.label == '我的订单') {
					this.limit = 10
					this.page = 1
					this.dingdanSelect()
				}
				// if (tab._props.label == '兑换记录') {
				// 	this.page = 1
				// 	this.limit = 10
				// 	this.youhuiquanSelect()
				// }
				if (tab._props.label == '我的优惠卡') {
					this.page = 1
					this.limit = 10
					this.youhuikaSelect()
				}
				if (tab._props.label == '我的圈子') {
					this.dataSelectQz()
				}
				if (tab._props.label == '我的活动') {
					this.limit = 10
						this.page = 1
						this.lySelect()
				}
				if (tab._props.label == '我的报名') {
					this.limit = 10
					this.page = 1
					this.yuewanSelect()
				}
			},
			handleSizeChangeYw(val) {
				this.limit = val
				this.yuewanSelect()
			},
			handleCurrentChangeYw(val) {
				this.page = val
				this.yuewanSelect()
			},
			handleSizeChangeLw(val) {
				this.limit = val
				this.lySelect()
			},
			handleCurrentChangeLw(val) {
				this.page = val
				this.lySelect()
			},
			handleSizeChangeQz(val) {
				this.limit = val;
				this.dataSelectQz()
			},
			handleCurrentChangeQz(val) {
				this.page = val;
				this.dataSelectQz()
			},
			handleSizeChange1(val) {
				this.size = val
				this.userSelect1()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.userSelect1()
			},
			handleSizeChange2(val) {
				this.size = val
				this.walletSelect()
			},
			handleCurrentChange2(val) {
				this.page = val
				this.walletSelect()
			},
			handleSizeChangeShop(val) {
				this.size = val
				this.walletSelectShop()
			},
			handleCurrentChangeShop(val) {
				this.page = val
				this.walletSelectShop()
			},
			handleSizeChangeSy(val) {
				this.size = val
				this.walletSelectS()
			},
			handleCurrentChangeSy(val) {
				this.page = val
				this.walletSelectS()
			},
			handleSizeChangeJf(val) {
				this.size = val
				this.walletSelectJf()
			},
			handleCurrentChangeJf(val) {
				this.page = val
				this.walletSelectJf()
			},
			handleSizeChange3(val) {
				this.size = val
				this.rechargeSelect()
			},
			handleCurrentChange3(val) {
				this.page = val
				this.rechargeSelect()
			},

			handleSizeChange11(val) {
				this.size = val
				this.withdrawSelect()
			},
			handleCurrentChange11(val) {
				this.page = val
				this.withdrawSelect()
			},

			handleSizeChangeYhq(val) {
				this.size = val;
				this.dataSelectYhq()
			},
			handleCurrentChangeYhq(val) {
				this.page = val;
				this.dataSelectYhq()
			},
			handleSizeChangeDhq(val) {
				this.size = val;
				this.dataSelectDhq()
			},
			handleCurrentChangeDhq(val) {
				this.page = val;
				this.dataSelectDhq()
			},
			handleSizeChangeOr(val) {
				this.limit = val
				this.dingdanSelect()
			},
			handleCurrentChangeOr(val) {
				this.page = val
				this.dingdanSelect()
			},

			handleSizeChangeYhk(val) {
				this.limit = val
				this.youhuikaSelect()
			},
			handleCurrentChangeYhk(val) {
				this.page = val
				this.youhuikaSelect()
			},
			handleSizeChangeTd(val) {
				this.size = val
				this.teamSelect()
			},
			handleCurrentChangeTd(val) {
				this.page = val
				this.teamSelect()
			},
			handleSizeChangeBm(val) {
				this.limitB = val
				this.baomingSelect()
			},
			handleCurrentChangeBm(val) {
				this.pageB = val
				this.baomingSelect()
			},
			handleSizeChangeQd(val) {
				this.limitB = val
				this.qiandaoSelect()
			},
			handleCurrentChangeQd(val) {
				this.pageB = val
				this.qiandaoSelect()
			},
			handleSizeChangeXc(val) {
				this.limitB = val
				this.xiangceSelect()
			},
			handleCurrentChangeXc(val) {
				this.pageB = val
				this.xiangceSelect()
			},
			timeDate2() {
				this.rechargeSelect()
			},
			selectchaguan() {
				this.shopSelectchaguan()
			},
			//授权
			accredit(id, val) {
				this.$confirm(`确定要授权会员权限吗?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/user/user_vip_grant'),
						method: 'post',
						params: this.$http.adornParams({
							user_id: id,
							type: val == 0 ? 1 : 0
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				}).catch(() => {})
			},
			// 更改状态
			stateChange(userId, type) {
				this.$confirm(`确定要更改用户状态吗?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`user/updateUserStatusByUserId?userId=${userId}`),
						method: 'get',
						data: this.$http.adornData({})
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
						} else {
							this.$message({
								message: data.msg,
								type: 'success',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			//获取台球馆
			shopSelectchaguan() {
				this.$http({
					url: this.$http.adornUrl('tearoom/selectTearoomList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': 100,
						'tearoomName': this.titleqqq,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataqqq = returnData
				})
			},
			//修改用户身份
			Changeuser(userId, type) {
				console.log(userId, type)
				if (this.tableData.tearoomId) {
					this.store_idT = this.tableData.tearoomId
					this.typeuser = 3
				} else {
					this.store_idT = ''
					this.typeuser = 1
				}
				this.store_id = ''
				this.useryonghuid = userId

				if (type == 2) {
					this.$notify({
						title: '警告',
						message: '改用户为商家无须更改身份',
						type: 'warning',
						duration: 1500,
					});
					this.dialogFormVisibleuser = false
				} else {
					this.dialogFormVisibleuser = true
					this.shopSelectchaguan()
				}
			},
			addbaojie(store_id) {
				this.store_id = store_id
				// this.btnisShow = true
				//调用倒计时方法
				this.StairNoticeTo1user();
			},
			StairNoticeTo1user() {
				if (this.typeuser == 3) {
					if (this.store_id == '') {
						this.$notify({
							title: '提醒',
							message: '请选择绑定的商户',
							type: 'warning',
							duration: 1500,
						});
						return
					}
				} else {
					this.store_id = 0
				}
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.useryonghuid,
						'tearoomId': this.store_id,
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
								this.dialogFormVisibleuser = false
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
			},
			// 获取数据列表
			dataSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/' + userId),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						let returnData = data.data;
						if(data.data.userEntity.vipIndex){
							for(var j in this.tableDataVip){
								if(data.data.userEntity.vipIndex==this.tableDataVip[j].vipIndex){
									data.data.userEntity.vipName = this.tableDataVip[j].vipName
								}
							}
						}
						this.userEntity = returnData;
						this.tableData = returnData.userEntity
						this.phone = returnData.mobile
						if(returnData.userCertification){
							this.userCertification = returnData.userCertification
						}
						
					}
				})
				// 获取积分
				this.$http({
					url: this.$http.adornUrl('integral/selectByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'userId':userId,
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						let returnData = data.data;
						this.userEntity = returnData;
						this.jifenData = returnData
					}
				})
			},
			// 获取团队成员
			teamSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('orders/selectTeamUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'userId': userId,
						'page': this.page,
						'limit': this.size,
						'type': this.classify
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableDatamin = returnData.list;
						this.totalnum = returnData.totalCount
					}
				})
			},
			// 获取用户消息
			userSelect1() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'state': this.states,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.userData = returnData;
				})
			},
			// 获取用户订单消息
			userSelect2() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'state': this.states,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.userData = returnData;
				})
			},
			// 获取消息推送
			userSelect4() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/user/user_msg_push'),
					method: 'get',
					params: this.$http.adornParams({
						user_id: userId,
						page: this.page,
						num: this.size
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.userData = returnData;
				})
			},
			// 获取用户提现记录
			withdrawSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('/cash/selectPayDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.withdrawData = returnData;
					}
				})
			},
			// 获取我的积分
			integralSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('integral/details'),
					method: 'get',
					params: this.$http.adornParams({
						'userId': userId,
						'page': this.page,
						'limit': this.size
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.integralData = returnData;
				})
			},
			// 获取钱包明细
			walletSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('Details/balanceDetailed'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.walletData = returnData;
					}
				})
			},
			walletSelectShop() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('Details/selectShopUserMoneyDetailsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.walletData = returnData;
					}
				})
			},
			// 分销收益明细
			walletSelectS() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('Details/selectInviteMoneyDetailsUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.walletData = returnData;
					}
				})
			},
			// 积分明细
			walletSelectJf() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('integral/details'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.walletData = returnData;
					}
				})
			},
			// 获取支付明细
			rechargeSelect() {
				if (this.endTime == '') {
					this.endTime = this.info.stockDate
				}
				if (this.startTime == '') {
					this.startTime = this.info2.stockDate2
				}
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRechargeByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data
						this.rechargeData = returnData
					}
				})
				this.tableDataLoading = true
			},
			// 获取用户评价
			userDiscuss() {
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('comment/selectCommentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.DiscussData = returnData
					}
				})
			},
			// 不可提现金额支付
			rechargenone(index) {
				this.indexType = index

				this.type = ''
				this.money = ''
				this.dialogFormVisible1 = true
				this.tableDataLoadingje = false
			},
			StairNoticeTo1() {
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择修改类型',
						type: 'warning'
					})
					return
				}
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入金额',
						type: 'warning'
					})
					return
				}
				if (this.indexType == 1) {
					if (Number(this.userEntity.money) <= 0) {
						if (this.type == 2) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '当前会员卡余额已为0，不可在减少！',
								type: 'warning'
							})
							return
						}
					}
					if (this.type == 2) {
						if (Number(this.userEntity.money) < Number(this.money)) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '减少金额不能多于：' + this.userEntity.money,
								type: 'warning'
							})
							return
						}
					}
					var url = `user/addCannotMoney/${userId}/${this.money}/${this.type}`
				} else {

					if (Number(this.userEntity.inviteMoney) <= 0) {
						if (this.type == 2) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '当前收益金额已为0，不可在减少！',
								type: 'warning'
							})
							return
						}
					}
					if (this.type == 2) {
						if (Number(this.userEntity.inviteMoney) < Number(this.money)) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '减少金额不能多于：' + this.userEntity.inviteMoney,
								type: 'warning'
							})
							return
						}
					}
					var url = `user/updateInviteMoney/${userId}/${this.money}/${this.type}`
				}
				this.tableDataLoadingje = true
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.type = ''
								this.money = ''
								this.tableDataLoadingje = false
								this.dataSelect()
							}
						})
						this.dialogFormVisible1 = false
					} else {
						this.$message.error(data.msg)
					}
				})
			},
			// 优惠券
			dataSelectYhq() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('selfCouponUser/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'size': this.size,
						'couponName': '',
						'type': '',
						'nickName': '',
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataYhq = returnData
				})
			},
			// 兑换券
			dataSelectDhq() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByType'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'state': 100,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataYhq = returnData
				})
			},
			// 修改信息弹框
			ChangeuserUpdate(row, index) {
				this.typeT = index
				this.type = ''
				if (index == 3) {
					this.money = row.userName
				} else if (index == 4) {
					this.money = row.phone
				} else if (index == 5) {
					this.money = row.avatar
				} else if (index == 6) {
					this.money = row.inviterCode
				} else if (index == 7) {
					this.type = 1
					this.money = ''
				} else if (index == 1) {
					this.money = row.zhiRate
				} else if (index == 2) {
					this.money = row.feiRate
				} else{
					this.type = 1
					this.money = ''
					
				}
				this.dialogFormVisibleXx = true
			},
			handleAvatarSuccess1(file) {
				this.money = file.data;
			},
			// 修改信息
			StairNoticeToXx() {
				let userId = this.$route.query.userId
				var datas = {
					userId: userId
				}
				if (this.typeT == 1) {
					var texts = '请输入佣金比例'
					datas.zhiRate = this.money
				}
				if (this.typeT == 2) {
					var texts = '请输入佣金比例'
					datas.feiRate = this.money
				}
				if (this.typeT == 3) {
					var texts = '请输入用户昵称'
					datas.userName = this.money
				}
				if (this.typeT == 4) {
					var texts = '请输入手机号'
					datas.phone = this.money
				}
				if (this.typeT == 5) {
					var texts = '请上传头像'
					datas.avatar = this.money
				}
				if (this.typeT == 6) {
					var texts = '请输入邀请人邀请码'
					datas.inviterCode = this.money
				}
				if (this.money === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: texts,
						type: 'warning'
					})
					return
				}
				if (this.typeT == 7) {
					var texts = '请输入积分'
					datas.integral = this.money
					datas.type = this.type
					this.$http({
						url: this.$http.adornUrl('integral/updateUserIntegral'),
						method: 'post',
						params: this.$http.adornParams(datas)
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
							this.dialogFormVisibleXx = false
						} else {
							this.$message.error(data.msg)
						}
					})
				} else {
					this.$http({
						url: this.$http.adornUrl('user/updateUserByUserId'),
						method: 'post',
						data: this.$http.adornData(datas)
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
							this.dialogFormVisibleXx = false
						} else {
							this.$message.error(data.msg)
						}
					})
				}
			},
			// 我的订单
			dingdanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'phone': '',
						'userName': '',
						'goodsName': '',
						'ordersNo': '',
						'status': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
			// 兑换记录
			youhuiquanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/sdkInfo/getSdkList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'sdkRemarks': '',
						'status': '',
						'typeId': '',
						'nickName': '',
						'sdkContent': '',
						'userId': userId
					})
				}).then(({
					data
				}) => {
					console.log(data)
					this.tableDataLoading = false
					let returnData = data.data
					this.kamiData = returnData
				})
			},
			// 我的优惠卡
			youhuikaSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('myCard/selectMyCardList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'cardType': '',
						'cardName': '',
						'userId': userId,
						'userName': '',
						'phone': '',
						'orderTakingId': '',
						'status': ''
					})
				}).then(({
					data
				}) => {
					console.log(data)
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
			ageChange(userId, age, index) {
				
				if (index == 5) {
					this.age = ''
					this.type = 1
					this.titles = '次数'
				}
				
				this.dialogFormVisible2 = true
			},
			StairNoticeTo4() {
				let userId = this.$route.query.userId
				let datas = {}
				datas.userId = userId
				if (this.titles == '次数') {
					datas.num = this.age
					datas.type = this.type
					this.$http({
						url: this.$http.adornUrl('admin/createCountRecord/giveUserCreateCount'),
						method: 'post',
						params: this.$http.adornParams(datas)
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dialogFormVisible2 = false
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
					return
				}
			},
			// 我的报名
			yuewanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('activityApply/selectActivityApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'status': '',
						'activityId': '',
						'activityName': '',
						'userName': '',
						'phone': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.data.list.length > 0) {
						for (var i in data.data.list) {
							let payMoney = ''
							let zhiMoney = ''
							let feiMoney = ''
							if (data.data.list[i].payMoney) {
								payMoney = Number(data.data.list[i].payMoney)
							} else {
								payMoney = 0
							}
							if (data.data.list[i].zhiMoney) {
								zhiMoney = Number(data.data.list[i].zhiMoney)
							} else {
								zhiMoney = 0
							}
							if (data.data.list[i].feiMoney) {
								feiMoney = Number(data.data.list[i].feiMoney)
							} else {
								feiMoney = 0
							}
							data.data.list[i].pingMoney = (payMoney - zhiMoney - feiMoney).toFixed(2)
						}
					}
					let returnData = data.data;
					this.yuewanData = returnData;
				})
			},
			// 我的活动
			lySelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userName': '',
						'phone': '',
						'status': '',
						'activityName': '',
						'city': '',
						'activityType': '',
						'gameId': '',
						'userId': userId
					})
			
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.liwuData = returnData;
				})
			},
			// 我的圈子
			dataSelectQz() {
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/groupPlan/groupPlanList'),
					method: 'post',
					data: this.$http.adornData({
						'pageNum': this.page,
						'pageSize': this.limit,
						'adminUserName': '',
						'circleName': '',
						'circleStatus': '',
						'circleType': '',
						'startTime': '',
						'endTime': '',
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataQz = returnData
				})
			},
			// 报名列表弹框
			shenhe(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleBm = true
				this.baomingSelect()
			},
			// 获取报名列表
			baomingSelect() {
				this.$http({
					url: this.$http.adornUrl('activityApply/selectActivityApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'activityId': this.activityId,
						'activityName': '',
						'userName': '',
						'phone': '',
						'status': '',
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					if (data.code == 0) {
						this.tableDataLoading = false
						if (data.data.list.length > 0) {
							for (var i in data.data.list) {
								let payMoney = ''
								let zhiMoney = ''
								let feiMoney = ''
								if (data.data.list[i].payMoney) {
									payMoney = Number(data.data.list[i].payMoney)
								} else {
									payMoney = 0
								}
								if (data.data.list[i].zhiMoney) {
									zhiMoney = Number(data.data.list[i].zhiMoney)
								} else {
									zhiMoney = 0
								}
								if (data.data.list[i].feiMoney) {
									feiMoney = Number(data.data.list[i].feiMoney)
								} else {
									feiMoney = 0
								}
								data.data.list[i].pingMoney = (payMoney - zhiMoney - feiMoney).toFixed(2)
							}
						}
						let returnData = data.data
						this.baomingData = returnData
					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning'
						});
					}
				})
			},
			// 签到列表弹框
			qiandao(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleQd = true
				this.qiandaoSelect()
			},
			// 获取签到列表
			qiandaoSelect() {
				this.$http({
					url: this.$http.adornUrl(`message/selectActivitySignList`),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'state': 110,
						'platform': '',
						'activityId': this.activityId
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data
						this.baomingData = returnData
					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning'
						});
					}
				})
			},
			// 活动相册弹框
			xiangce(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleXc = true
				this.xiangceSelect()
			},
			xiangceSelect() {
				this.tableDataLoadingB = true
				this.$http({
					url: this.$http.adornUrl('activityPhoto/selectActivityPhotoList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'userName': '',
						'activityName': '',
						'phone': '',
						'activityId': this.activityId
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					this.tableDataLoadingB = false
					if (data.code == 0) {
						let returnData = data.data
						this.baomingData = returnData
					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning'
						});
					}
				})
			},
			// 视频列表弹框
			vidoClick(row){
				this.ordersId = row.ordersId
				this.pageF = 1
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
			updatesVip(row){
				this.userIdss = row.userId
				if(row.vipIndex){
					this.vipIndex = row.vipIndex
				}else{
					this.vipIndex = ''
				}
				
				this.dataSelectVip()
				this.dialogFormVisible3 = true
			},
			dataSelectVip() {
				
				this.$http({
					url: this.$http.adornUrl('vip/selectVipList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 20,
						'vipName': '',
						'isEnable':'',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.tableDataVip = returnData.records
					this.dataSelect()
					// var datas = {
					// 	vipName:'非会员用户',
					// 	vipIndex:0,
					// }
					// this.tableDataVip.push(datas)
				})
			},
			StairNoticeTo3() {
				var datas = {}
				datas.vipIndex = this.vipIndex
				datas.userId = this.userIdss
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					if(data.code==0){
						console.log('data', data)
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible3 = false
								this.dataSelect()
							}
						})
					}else{
						
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
							}
						})
					}
					
				})
			},
		},
		activated() {
			this.dataSelectVip()
			this.dataSelect()
		}
	}
</script>

<style scoped>
.user-detail-page {
	overflow-x: hidden;
}

.user-detail-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.user-detail-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.user-detail-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.user-detail-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.user-detail-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.user-detail-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #606266);
	white-space: nowrap;
}

.user-detail-page__filter-date {
	width: 160px;
}

.user-detail-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.user-detail-page__tab-filter {
	margin-bottom: 12px;
}

.user-detail-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.user-detail-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.user-detail-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.user-detail-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.user-detail-page__detail-card,
.user-detail-page__table-card {
	margin-top: 0;
	margin-bottom: 0;
}

.user-detail-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.user-detail-page__text-btn {
	color: var(--nf-brand, #ff3530) !important;
	background: transparent !important;
	border: none !important;
	padding-left: 8px;
}

.user-detail-page__money {
	color: var(--nf-brand, #ff3530);
	font-weight: 500;
}

.user-detail-page__danger-text {
	color: #f56c6c;
}

.user-detail-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.user-detail-page__brand-text {
	color: var(--nf-brand, #ff3530);
}

.user-detail-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.user-detail-page >>> .el-table td,
.user-detail-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.user-detail-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.user-detail-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.detailtabel h2 {
	margin-top: 0;
}

.detailtabel .table_main table {
	width: 100%;
}

.detailtabel .table_main {
	border: none;
}

.detailtabel table tr {
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.detailtabel table tr th {
	background-color: #f7f8fa;
	padding: 12px 16px;
	border-right: 1px solid var(--nf-border, #e8eaed);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.detailtabel table tr td {
	padding: 12px 16px;
	border-right: 1px solid var(--nf-border, #e8eaed);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
	background: #fff;
}

.detailtabel table th {
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
	font-size: 13px;
	line-height: 1.5;
}

.border-rt {
	border-right: none !important;
}

.border-bt {
	border-bottom: none !important;
}

.table_main tr td.border-rt {
	width: 20%;
}
</style>