<template>
	<div class="merch-income-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">商家管理</span>
			<h1 class="merch-income-page__title">台球馆详情</h1>
			<p class="merch-income-page__desc">查看与编辑台球馆信息、收入统计、桌台管理与订单数据</p>
		</div>

		<div v-show="activeName === 'first'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">操作</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-actions">
					<el-button v-if="isbtn" size="small" type="primary" icon="el-icon-edit"
						:disabled="!isAuth('merchantList:update')" @click="updates">修改</el-button>
					<template v-if="!isbtn">
						<el-button size="small" type="info" @click="cancel">取消</el-button>
						<el-button size="small" type="primary" @click="saveClick">保存</el-button>
					</template>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'second'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">统计筛选</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">查询维度</span>
					<el-select class="merch-income-page__filter-select" v-model="way" @change="animeDat">
						<el-option v-for="(item,index) in ways" :key="index" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">统计日期</span>
					<el-date-picker class="merch-income-page__filter-date" v-model="info.stockDate" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间" @change="timeDate">
					</el-date-picker>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'shop'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">筛选条件</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">台球桌名称</span>
					<el-input class="merch-income-page__filter-input" @keydown.enter.native="select" clearable placeholder="请输入台球桌名称" v-model="title"></el-input>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">台球桌状态</span>
					<el-select class="merch-income-page__filter-select" v-model="status" placeholder="请选择台球桌状态" @change="select(status)">
						<el-option v-for="item in statusmain" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="merch-income-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button size="small" type="primary" plain :disabled="!isAuth('merchantList:add')" @click="addShop(1)">添加</el-button>
					<el-button size="small" type="primary" @click="transferClcik(1)" :disabled="checkBoxData.length <= 0">批量下载二维码</el-button>
					<el-button size="small" type="warning" @click="jiageClcik()" :disabled="checkBoxData.length <= 0">批量修改价格</el-button>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'shopQp'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">筛选条件</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">棋牌桌名称</span>
					<el-input class="merch-income-page__filter-input" @keydown.enter.native="select" clearable placeholder="请输入棋牌桌名称" v-model="title"></el-input>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">棋牌桌状态</span>
					<el-select class="merch-income-page__filter-select" v-model="status" placeholder="请选择棋牌桌状态" @change="select(status)">
						<el-option v-for="item in statusmain" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="merch-income-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button size="small" type="primary" plain :disabled="!isAuth('merchantList:add')" @click="addShop(2)">添加</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
					<el-button size="small" type="primary" @click="transferClcik(1)" :disabled="checkBoxData.length <= 0">批量下载二维码</el-button>
					<el-button size="small" type="warning" @click="jiageClcik()" :disabled="checkBoxData.length <= 0">批量修改价格</el-button>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'order'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">筛选条件</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">订单状态</span>
					<el-select class="merch-income-page__filter-select" v-model="statusorder" placeholder="请选择订单状态" @change="select1(statusorder)">
						<el-option v-for="item in statusmain1" :key="item.value" :label="item.label" :value="item.value"></el-option>
					</el-select>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">订单号</span>
					<el-input class="merch-income-page__filter-input" @keydown.enter.native="select1" clearable placeholder="请输入订单号" v-model="orderNum"></el-input>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">预约人电话</span>
					<el-input class="merch-income-page__filter-input merch-income-page__filter-input--wide" @keydown.enter.native="select1" placeholder="请输入预约人电话" v-model="orderType"></el-input>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">预约人姓名</span>
					<el-input class="merch-income-page__filter-input merch-income-page__filter-input--wide" @keydown.enter.native="select1" placeholder="请输入预约人姓名" v-model="userName"></el-input>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">台球馆名称</span>
					<el-input class="merch-income-page__filter-input merch-income-page__filter-input--wide" @keydown.enter.native="select1" placeholder="请输入台球馆名称" v-model="ordersUserName"></el-input>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">开始时间</span>
					<el-date-picker class="merch-income-page__filter-date" v-model="startTime" align="right" type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间"></el-date-picker>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">截止时间</span>
					<el-date-picker class="merch-income-page__filter-date" v-model="endTime" align="right" type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间"></el-date-picker>
				</div>
				<div class="merch-income-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select1">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans1">重置</el-button>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'issue'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">操作</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="copeTypeBtn()">刷新</el-button>
					<el-button size="small" type="primary" plain :disabled="!isAuth('coupon:issue')" @click="issue()">发布</el-button>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'record'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">筛选条件</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">优惠券名称</span>
					<el-input class="merch-income-page__filter-input merch-income-page__filter-input--wide" @keydown.enter.native="select3" clearable placeholder="请输入优惠券名称" v-model="couponName"></el-input>
				</div>
				<div class="merch-income-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select3">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans3">重置</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="select3">刷新</el-button>
				</div>
			</div>
		</div>

		<div v-show="activeName === 'kaitaishichang'" class="nf-filter-card">
			<div class="merch-income-page__filter-header">筛选条件</div>
			<div class="merch-income-page__filter-body">
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">开始时间</span>
					<el-date-picker class="merch-income-page__filter-date" v-model="startTime" align="right" type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间"></el-date-picker>
				</div>
				<div class="merch-income-page__filter-item">
					<span class="merch-income-page__filter-label">截止时间</span>
					<el-date-picker class="merch-income-page__filter-date" v-model="endTime" align="right" type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间"></el-date-picker>
				</div>
				<div class="merch-income-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select4">查询</el-button>
				</div>
			</div>
		</div>

		<div class="merch-income-page__tabs">
		<el-tabs v-model="activeName" @tab-click="handleClick">
		<el-tab-pane label="台球馆信息" name="first">
			<div class="nf-table-card merch-income-page__detail-card">
				<div class="merch-income-page__section">
					<div class="merch-income-page__section-title">店铺信息</div>
					<div class="merch-income-page__form-body">
						<div class="content_item">
							<div style="display: flex;align-items: center;margin: 2% 0;">
								<span style="display: inline-block;text-align: left;width: 120px;">店铺logo：</span>
								<div v-if="isshow"
									style="width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
									<img v-if="logo" :src="logo" class="avatar"
										style="width: 148px;height: 148px;border-radius:6px;" />
								</div>
								<div v-if="!isshow"
									style="width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
									<el-upload class="avatar-uploader" v-model="logo"
										:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
										:on-success="handleAvatarSuccess">
										<img v-if="logo" :src="logo" class="avatar"
											style="width: 148px;height: 148px;border-radius:6px;" />
										<i v-else class="el-icon-plus avatar-uploader-icon"
											style="font-size: 28px;color: #8c939d"></i>
									</el-upload>
								</div>
							</div>
						</div>
						<!-- <div class="content_item">
							<div style="display: flex;align-items: center;margin: 2% 0;">
								<span style="display: inline-block;text-align: left;width: 120px;">店铺轮播图：</span>
								<div style="display: flex;" v-if="isshow">
									<div v-for="(item,index) of imgs" :key="index" style="display: inline-block;">
										<div style="position: relative;margin: 5px;">
											<img :src="item" class="avatar"
												style="width:148px;height: 148px;border-radius: 6px;" />

										</div>
									</div>
								</div>
								<div style="display: flex;" v-if="!isshow">
									<div v-for="(item,index) of imgs" :key="index" style="display: inline-block;">
										<div style="position: relative;margin: 0 5px;">
											<img :src="item" class="avatar"
												style="width:148px;height: 148px;border-radius: 6px;" />
											<div @click="clear(index)" class="divhove" v-if="imgs">
												<i class="el-icon-delete"
													style="margin: 0;font-size: 18px;color: #fff;"></i>
											</div>
										</div>
									</div>
									<el-upload class="avatar-uploader"
										style="width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;"
										:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
										:on-success="handleUploadSuccess" :on-change="handleChange">
										<i class="el-icon-plus"></i>
									</el-upload>
								</div>
							</div>
						</div> -->
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;display: inline-block;">绑定用户:</span>
							<el-input v-model="nickName1" v-if="isshow" disabled style="width:50%;" class="margin15"
								placeholder="请选择绑定用户">
							</el-input>
							<el-input v-model="nickName1" v-if="!isshow" @focus="userselect()" style="width:50%;"
								class="margin15" placeholder="请选择绑定用户">
							</el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;display: inline-block;">员工用户:</span>
							<div v-if="isshow" style="display: inline-block;width: auto;">
								<span v-if="userEntityList" style="display: inline-block;width: auto;">
									<el-tag v-for="(item,index) of userEntityList" :key="index"
										type="info">{{item.userName}}</el-tag>
								</span>
							</div>
							<div v-if="!isshow" style="display: inline-block;width: auto;">
								<span v-if="userEntityList" style="display: inline-block;width: auto;">
									<el-tag v-for="(item,index) of userEntityList" :key="index" type="info" closable
										@close="ygClose(index)">{{item.userName}}</el-tag>
								</span>
								<el-button icon="el-icon-plus" size="mini" plain circle type="primary"
									@click="userselectYg()"></el-button>

							</div>
						</div>
						<div class="content_item">
							<span style="width: 120px;text-align: left;display:inline-block;">店铺名称:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入店铺名称"
								v-model="storeName" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入店铺名称"
								v-model="storeName" autosize></el-input>
						</div>
						<!-- <div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">计费(每小时):</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入计费(每小时)"
								v-model="margin_charge" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入计费(每小时)"
								v-model="margin_charge" autosize></el-input>
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">押金:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入押金"
								v-model="margin_charge" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入押金"
								v-model="margin_charge" autosize></el-input>
						</div> -->
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">佣金比例:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入佣金比例"
								v-model="rate" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入佣金比例"
								v-model="rate" autosize></el-input>
						</div>

						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">设备标识码:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入设备标识码"
								v-model="keyCode" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入设备标识码"
								v-model="keyCode" autosize></el-input>
						</div>

						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">wifi账号:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入wifi账号"
								v-model="wifiNo" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入wifi账号"
								v-model="wifiNo" autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">wifi密码:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入wifi密码"
								v-model="wifiPwd" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入wifi密码"
								v-model="wifiPwd" autosize></el-input>
						</div>
						<!-- <div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">语音播报token:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入语音播报token"
								v-model="yyToken" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入语音播报token"
								v-model="yyToken" autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">语音播报ID:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入语音播报ID"
								v-model="yyId" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入语音播报ID"
								v-model="yyId" autosize></el-input>
						</div> -->

						<!-- <div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">押金:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入押金"
								v-model="cashPledge" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入押金"
								v-model="cashPledge" autosize></el-input>
						</div> -->
						<!-- <div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">每小时价格:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入每小时价格"
								v-model="hourPrice" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入每小时价格"
								v-model="hourPrice" autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">每分钟价格:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入每分钟价格"
								v-model="minutePrice" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入每分钟价格"
								v-model="minutePrice" autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">预约价格:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入预约价格"
								v-model="subscription" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入预约价格"
								v-model="subscription" autosize></el-input>
						</div> -->



						<!-- <div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">店铺评分:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入店铺评分"
								v-model="score" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入店铺评分"
								v-model="score" autosize></el-input>
						</div> -->
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">店铺销量:</span>
							<el-input style="width:50%;" disabled class="margin15" v-model="sale" autosize></el-input>
						</div>
						<!-- <div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">店铺标签:</span>
							<div v-if="isshow" style="display: inline-block;width: auto;">
								<span v-if="store_lable" style="display: inline-block;width: auto;">
									<el-tag v-for="(item,index) of store_lable" :key="index"
										type="info">{{item}}</el-tag>
								</span>
							</div>
							<div v-if="!isshow" style="display: inline-block;width: auto;">
								<span v-if="store_lable" style="display: inline-block;width: auto;">
									<el-tag v-for="(item,index) of store_lable" :key="index" type="info" closable
										@close="bqClose(index)">{{item}}</el-tag>
								</span>
								<el-input style="width:100px;" class="margin15" placeholder="请输入标签" v-model="bq"
									autosize @keydown.enter.native="addBq"></el-input>
								<el-button type="primary" plain @click="addBq()">确定</el-button>
							</div>
						</div> -->
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">城市：</span>
							<el-cascader v-if="isshow" disabled style="width:50%" size="large" :options="options"
								ref="cascaderAddr" v-model="storeAddress" :placeholder="storeAddre"
								@change="handleChange55" :value="storeAddre">
							</el-cascader>
							<el-cascader v-if="!isshow" style="width:50%" size="large" :options="options"
								ref="cascaderAddr" v-model="storeAddress" :placeholder="storeAddre"
								@change="handleChange55" :value="storeAddre">
							</el-cascader>
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">店铺地址:</span>
							<el-input style="width:50%;" v-if="isshow" disabled class="margin15" placeholder="请输入店铺地址"
								v-model="shipAddress" autosize></el-input>
							<el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入店铺地址"
								v-model="shipAddress" autosize @keydown.enter.native="selectDz"></el-input>
							<el-button v-if="!isshow" type="info" plain @click="selectDz()">获取经纬度</el-button>
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">店铺经度:</span>
							<el-input style="width:50%;" disabled class="margin15" placeholder="请输入店铺经度"
								v-model="store_lat" autosize></el-input>
							<!-- <el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入店铺经度"
								v-model="store_lat" autosize></el-input> -->
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">店铺纬度:</span>
							<el-input style="width:50%;" disabled class="margin15" placeholder="请输入店铺纬度"
								v-model="store_lng" autosize></el-input>
							<!-- <el-input style="width:50%;" v-if="!isshow" class="margin15" placeholder="请输入店铺纬度"
								v-model="store_lng" autosize></el-input> -->
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">开店时间：</span>
							<el-time-select v-if="isshow" disabled v-model="openTime" :picker-options="{
						  start: '00:00',
						  step: '00:01',
						  end: '23:59'
						}" placeholder="选择开店时间" style="width:50%;">
							</el-time-select>
							<el-time-select v-if="!isshow" v-model="openTime" :picker-options="{
							  start: '00:00',
							  step: '00:01',
							  end: '23:59'
							}" placeholder="选择开店时间" style="width:50%;">
							</el-time-select>
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">闭店时间：</span>
							<el-time-select v-if="isshow" disabled v-model="closeTime" :picker-options="{
						  start: '00:00',
						  step: '00:01',
						  end: '23:59'
						}" placeholder="选择闭店时间" style="width:50%;">
							</el-time-select>
							<el-time-select v-if="!isshow" v-model="closeTime" :picker-options="{
							  start: '00:00',
							  step: '00:01',
							  end: '23:59'
							}" placeholder="选择闭店时间" style="width:50%;">
							</el-time-select>
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">店铺状态:</span>
							<div class="margin15" style="margin-left: 123px;margin-top: -13px;">
								<el-radio-group v-if="isshow" disabled v-model="banstatus"
									@change="merchClick(banstatus)">
									<el-radio :label="1">正常</el-radio>
									<el-radio :label="2">打烊</el-radio>
									<el-radio :label="3">今日已满</el-radio>
								</el-radio-group>
							</div>
							<div class="margin15" style="margin-left: 123px;margin-top: -13px;">
								<el-radio-group v-if="!isshow" v-model="banstatus" @change="merchClick(banstatus)">
									<el-radio :label="1">正常</el-radio>
									<el-radio :label="2">打烊</el-radio>
									<el-radio :label="3">今日已满</el-radio>
								</el-radio-group>
							</div>
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">零钱操作权限:</span>
							<div class="margin15" style="margin-left: 123px;margin-top: -13px;">
								<el-radio-group v-if="isshow" disabled v-model="moneyScope">
									<el-radio :label="1">有加减</el-radio>
									<el-radio :label="2">有加</el-radio>
									<el-radio :label="3">有减</el-radio>
									<el-radio :label="4">没有</el-radio>
								</el-radio-group>
							</div>
							<div class="margin15" style="margin-left: 123px;margin-top: -13px;">
								<el-radio-group v-if="!isshow" v-model="moneyScope">
									<el-radio :label="1">有加减</el-radio>
									<el-radio :label="2">有加</el-radio>
									<el-radio :label="3">有减</el-radio>
									<el-radio :label="4">没有</el-radio>
								</el-radio-group>
							</div>
						</div>
						<div class="content_item">
							<span style="display: inline-block;text-align: left;width: 120px;">是否开启预定:</span>
							<div class="margin15" style="margin-left: 123px;margin-top: -13px;">
								<el-radio-group v-if="isshow" disabled v-model="isReserve">
									<el-radio :label="1">是</el-radio>
									<el-radio :label="2">否</el-radio>
								</el-radio-group>
							</div>
							<div class="margin15" style="margin-left: 123px;margin-top: -13px;">
								<el-radio-group v-if="!isshow" v-model="isReserve">
									<el-radio :label="1">是</el-radio>
									<el-radio :label="2">否</el-radio>
								</el-radio-group>
							</div>
						</div>
					</div>
				</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="台球馆收入" name="second">
			<div class="nf-table-card merch-income-page__table-card">
			<el-row :gutter="12" class="merch-income-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-s-finance"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">总收入</div>
							<div class="merch-income-page__kpi-value"><span>{{income.sumMoney?income.sumMoney:0 | numFilter}}</span>元</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-coin"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">当前收入</div>
							<div class="merch-income-page__kpi-value"><span>{{income.money?income.money:0 | numFilter}}</span>元</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-chat-dot-round"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">微信收入</div>
							<div class="merch-income-page__kpi-value"><span>{{income.wxMoney?income.wxMoney:0 | numFilter}}</span>元</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-wallet"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">支付宝收入</div>
							<div class="merch-income-page__kpi-value"><span>{{income.zfbMoney?income.zfbMoney:0 | numFilter}}</span>元</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<el-row :gutter="12" class="merch-income-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-money"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">零钱收入</div>
							<div class="merch-income-page__kpi-value"><span>{{income.lqMoney?income.lqMoney:0 | numFilter}}</span>元</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-date"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">订单年成交量</div>
							<div class="merch-income-page__kpi-value"><span>{{income.yearCount?income.yearCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-tickets"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">订单月成交量</div>
							<div class="merch-income-page__kpi-value"><span>{{income.monthCount?income.monthCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-time"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">订单日成交量</div>
							<div class="merch-income-page__kpi-value"><span>{{income.dayCount?income.dayCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<!-- 台球馆收入明细 -->
			<div class="merch-income-page__table-section">
				<el-table :data="tableDataqqq.list">
					<el-table-column prop="goodsId" label="编号" width="100">
					</el-table-column>
					<!-- <el-table-column fixed prop="goodsCoverImage" label="台球桌图片">
						<template slot-scope="scope">
							<div v-if="scope.row.goodsCoverImage">
								<span v-for="(item,index) in scope.row.goodsCoverImage.split(',')">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt=""
											slot="reference">
										<img style="width: 300px; height: 300px" :src="item" alt="">
									</el-popover>
								</span>
							</div>
							<div v-else>暂无图片</div>
						</template>
					</el-table-column> -->
					<el-table-column prop="goodsName" label="台球桌名称">
					</el-table-column>
					<!-- <el-table-column prop="price" label="小时价">
						<template slot-scope="scope">
							<span>{{scope.row.price?scope.row.price:0 }}/h</span>
						</template>
					</el-table-column> -->
					<el-table-column fixed="right" prop="status" label="台球桌状态">
						<template slot-scope="scope">
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.status === 1 ">上架</span>
							<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.status === 2 ">下架</span>
						</template>
					</el-table-column>
					<el-table-column prop="sumMoney" label="台球桌总收益">
						<template slot-scope="scope">
							<span>{{scope.row.sumMoney?scope.row.sumMoney:0 }}</span>
						</template>
					</el-table-column>
				</el-table>
				<div class="merch-income-page__pagination">
					<el-pagination @size-change="handleSizeChangeYe1" @current-change="handleCurrentChangeYe1"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableDataqqq.totalCount">
					</el-pagination>
				</div>
			</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="台球馆统计" name="secondQ">
			<div class="nf-table-card merch-income-page__table-card">
			<div class="merch-income-page__section-title">店铺收益</div>
			<el-row :gutter="12" class="merch-income-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-s-finance"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">总收益</div>
							<div class="merch-income-page__kpi-value"><span>{{totalRevenue.sumMoney?totalRevenue.sumMoney:0 | numFilter}}</span>元</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-tickets"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">总订单</div>
							<div class="merch-income-page__kpi-value"><span>{{totalRevenue.sumCount?totalRevenue.sumCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-s-grid"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">台球桌数量</div>
							<div class="merch-income-page__kpi-value"><span>{{totalRevenue.goodsCount?totalRevenue.goodsCount:0 }}</span>个</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<div class="merch-income-page__section-title">订单数量</div>
			<el-row :gutter="12" class="merch-income-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-time"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">待支付订单</div>
							<div class="merch-income-page__kpi-value"><span>{{orders.dzfCount?orders.dzfCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-document"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">待使用订单</div>
							<div class="merch-income-page__kpi-value"><span>{{orders.dsyCount?orders.dsyCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-video-play"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">使用中订单</div>
							<div class="merch-income-page__kpi-value"><span>{{orders.syzCount?orders.syzCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
				<el-col :xs="12" :sm="12" :md="6">
					<div class="merch-income-page__kpi-card">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-circle-check"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">已完成订单</div>
							<div class="merch-income-page__kpi-value"><span>{{orders.ywcCount?orders.ywcCount:0}}</span>单</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<div class="merch-income-page__section-title">店铺钱包</div>
			<el-row :gutter="12" class="merch-income-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6" v-if="userId">
					<div class="merch-income-page__kpi-card merch-income-page__kpi-card--tall">
						<div class="merch-income-page__kpi-icon"><i class="el-icon-wallet"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">钱包</div>
							<div class="merch-income-page__kpi-value"><span>{{tableDataQb.shopMoney?tableDataQb.shopMoney:0 | numFilter}}</span>元</div>
							<el-button size="mini" type="primary" plain :disabled="!isAuth('userList:updatejf')" @click="rechargenone()">修改金额</el-button>
						</div>
					</div>
				</el-col>
			</el-row>
			<div class="merch-income-page__section-title">钱包明细</div>
			<div class="merch-income-page__table-section">
				<el-table :data="tableDataQbL.list">
					<el-table-column prop="id" label="编号">
					</el-table-column>
					<el-table-column prop="title" label="标题">
					</el-table-column>
					<el-table-column prop="content" label="内容">
					</el-table-column>
					<el-table-column prop="money" label="金额">
						<template slot-scope="scope">
							<span style="color:limegreen;cursor: pointer;" v-if="scope.row.type == 1 ">+
								{{scope.row.money}}</span>
							<span style="color: #ff4949;cursor: pointer;" v-if="scope.row.type == 2 ">-
								{{scope.row.money}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间">
					</el-table-column>

				</el-table>
				<div class="merch-income-page__pagination">
					<el-pagination @size-change="handleSizeChangeYe1" @current-change="handleCurrentChangeYe1"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableDataQbL.totalCount">
					</el-pagination>
				</div>
			</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="台球桌管理" name="shop">
			<div class="nf-table-card merch-income-page__table-card">
			<el-table v-loading="tableDataLoading" :data="shopData.list" @selection-change="changeFun">
				<el-table-column type="selection">
				</el-table-column>
				<el-table-column fixed prop="goodsId" label="编号" width="80">
				</el-table-column>
				<!-- <el-table-column fixed prop="goodsCoverImage" label="台球桌图片">
          <template slot-scope="scope">
            <img :src="scope.row.goodsCoverImage" alt="" width="60" height="60">
          </template>
        </el-table-column> -->
				<el-table-column fixed prop="goodsCoverImage" label="开台前图片">
					<template slot-scope="scope">
						<img :src="scope.row.goodsCoverImage" alt="" width="60" height="60">
					</template>
				</el-table-column>
				<el-table-column fixed prop="goodsTitleImage" label="开台后图片">
					<template slot-scope="scope">
						<img :src="scope.row.goodsTitleImage" alt="" width="60" height="60">
					</template>
				</el-table-column>
				<el-table-column prop="goodsName" label="台球桌名称" width="200">
				</el-table-column>
				<el-table-column prop="goodsType" label="桌台信息" width="200">
				</el-table-column>
				<el-table-column prop="hourPrice" label="小时价">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.hourPrice?scope.row.hourPrice:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="minutePrice" label="分钟价">
					<template slot-scope="scope">
						<span
							style="color: #f56c6c;">{{scope.row.minutePrice?scope.row.minutePrice:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="cashPledge" label="押金">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.cashPledge?scope.row.cashPledge:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="subscription" label="预约价格">
					<template slot-scope="scope">
						<span
							style="color: #f56c6c;">{{scope.row.subscription?scope.row.subscription:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="yyToken" label="语音播报token" width="200">
				</el-table-column>
				<el-table-column prop="yyId" label="语音播报ID" width="200">
				</el-table-column>
				<el-table-column prop="sales" label="台球桌销量">
					<template slot-scope="scope">
						<span>{{scope.row.sales ? scope.row.sales : '0'}}</span>
					</template>
				</el-table-column>
				<el-table-column label="二维码" width="100">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="erweima(scope.row)" style="margin: 5px;">查看
						</el-button>
					</template>
				</el-table-column>
				<!-- <el-table-column prop="channels" label="子设备下的通道号">
				</el-table-column> -->
				<!-- <el-table-column prop="goodsTips" label="提示信息" width="200">
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>

				<el-table-column fixed="right" prop="status" label="台球桌状态">
					<template slot-scope="scope">
						<span style="color: #13ce66;cursor: pointer;" v-if="scope.row.status == 1 ">上架</span>
						<span style="color: #ff4949;cursor: pointer;" v-else-if="scope.row.status == 2 ">暂停使用</span>
						<span style="color: #ff3530;cursor: pointer;" v-else-if="scope.row.status == 3 ">清洁中</span>
						<span style="color: orange;cursor: pointer;" v-else-if="scope.row.status == 4 ">维护中</span>
						<span style="color: #999;cursor: pointer;" v-else-if="scope.row.status == 5 ">已打烊</span>
						<el-button size="mini" type="primary" plain :disabled="!isAuth('merchantList:update')"
							@click="UpdateStatus(scope.row)" style="margin-bottom: 5px;">修改</el-button>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="160" style="line-height: 33px;">
					<template slot-scope="scope">
						<!-- <el-button size="mini" type="info" @click="discuss(scope.$index, scope.row)"
							style="margin-bottom: 5px;margin-left: 10px;">台球桌评价</el-button> -->
						<el-button size="mini" type="primary" @click="shopDels(scope.row)"
							style="margin: 5px;">数据详情</el-button>
						<el-button size="mini" type="info" @click="discussTime(scope.row)" plain
							style="margin: 5px;">特殊时间</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('merchantList:update')"
							@click="shopUpdates(scope.$index, scope.row)" style="margin: 5px;">修改台球桌</el-button>
						<el-button size="mini" type="danger" @click="deleteq(scope.row)"
							:disabled="!isAuth('merchantList:delete')" style="margin: 5px;">删除台球桌</el-button>
						<el-button size="mini" type="warning" @click="kaideng(scope.row,1)"
							:disabled="!isAuth('merchantList:updateDeng')" style="margin: 5px;">开灯</el-button>
						<el-button size="mini" type="warning" plain @click="kaideng(scope.row,0)"
							:disabled="!isAuth('merchantList:updateDeng')" style="margin: 5px;">关灯</el-button>
						<el-button size="mini" type="danger" plain @click="liveBtn(scope.row)"
							style="margin: 5px;">直播</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="merch-income-page__pagination">
				<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="shopData.totalCount">
				</el-pagination>
			</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="棋牌桌管理" name="shopQp">
			<div class="nf-table-card merch-income-page__table-card">
			<el-table v-loading="tableDataLoading" :data="shopData.list" @selection-change="changeFun">
				<el-table-column type="selection">
				</el-table-column>
				<el-table-column fixed prop="goodsId" label="编号" width="80">
				</el-table-column>
				<!-- <el-table-column fixed prop="goodsCoverImage" label="台球桌图片">
		  <template slot-scope="scope">
		    <img :src="scope.row.goodsCoverImage" alt="" width="60" height="60">
		  </template>
		</el-table-column> -->
				<el-table-column fixed prop="goodsCoverImage" label="开台前图片">
					<template slot-scope="scope">
						<img :src="scope.row.goodsCoverImage" alt="" width="60" height="60">
					</template>
				</el-table-column>
				<el-table-column fixed prop="goodsTitleImage" label="开台后图片">
					<template slot-scope="scope">
						<img :src="scope.row.goodsTitleImage" alt="" width="60" height="60">
					</template>
				</el-table-column>
				<el-table-column prop="goodsName" label="棋牌桌名称" width="200">
				</el-table-column>
				<el-table-column prop="goodsType" label="桌台信息" width="200">
				</el-table-column>
				<el-table-column prop="price" label="台球桌小时价">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.price?scope.row.price:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="hourPrice" label="小时价">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.hourPrice?scope.row.hourPrice:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="minutePrice" label="分钟价">
					<template slot-scope="scope">
						<span
							style="color: #f56c6c;">{{scope.row.minutePrice?scope.row.minutePrice:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="cashPledge" label="押金">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.cashPledge?scope.row.cashPledge:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="subscription" label="预约价格">
					<template slot-scope="scope">
						<span
							style="color: #f56c6c;">{{scope.row.subscription?scope.row.subscription:0 | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="yyToken" label="语音播报token" width="200">
				</el-table-column>
				<el-table-column prop="yyId" label="语音播报ID" width="200">
				</el-table-column>
				<!-- <el-table-column prop="price" label="台球桌小时价">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.price?scope.row.price:0 | numFilter}}</span>
					</template>
				</el-table-column> -->
				<el-table-column prop="sales" label="棋牌桌销量">
					<template slot-scope="scope">
						<span>{{scope.row.sales ? scope.row.sales : '0'}}</span>
					</template>
				</el-table-column>
				<el-table-column label="二维码" width="100">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="erweima(scope.row)" style="margin: 5px;">查看
						</el-button>
					</template>
				</el-table-column>
				<!-- <el-table-column prop="channels" label="子设备下的通道号">
				</el-table-column> -->
				<!-- <el-table-column prop="goodsTips" label="提示信息" width="200">
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>

				<el-table-column fixed="right" prop="status" label="棋牌桌状态">
					<template slot-scope="scope">
						<span style="color: #13ce66;cursor: pointer;" v-if="scope.row.status == 1 ">上架</span>
						<span style="color: #ff4949;cursor: pointer;" v-else-if="scope.row.status == 2 ">暂停使用</span>
						<span style="color: #ff3530;cursor: pointer;" v-else-if="scope.row.status == 3 ">清洁中</span>
						<span style="color: orange;cursor: pointer;" v-else-if="scope.row.status == 4 ">维护中</span>
						<span style="color: #999;cursor: pointer;" v-else-if="scope.row.status == 5 ">已打烊</span>
						<el-button size="mini" type="primary" plain :disabled="!isAuth('merchantList:update')"
							@click="UpdateStatus(scope.row)" style="margin-bottom: 5px;">修改</el-button>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="160" style="line-height: 33px;">
					<template slot-scope="scope">
						<!-- <el-button size="mini" type="info" @click="discuss(scope.$index, scope.row)"
							style="margin-bottom: 5px;margin-left: 10px;">台球桌评价</el-button> -->
						<el-button size="mini" type="primary" @click="shopDels(scope.row)"
							style="margin: 5px;">数据详情</el-button>
						<el-button size="mini" type="info" @click="discussTime(scope.row)" plain
							style="margin: 5px;">特殊时间</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('merchantList:update')"
							@click="shopUpdates(scope.$index, scope.row)" style="margin: 5px;">修改棋牌桌</el-button>
						<el-button size="mini" type="danger" @click="deleteq(scope.row)"
							:disabled="!isAuth('merchantList:delete')" style="margin: 5px;">删除棋牌桌</el-button>
						<el-button size="mini" type="warning" @click="kaideng(scope.row,1)"
							:disabled="!isAuth('merchantList:updateDeng')" style="margin: 5px;">开灯</el-button>
						<el-button size="mini" type="warning" plain @click="kaideng(scope.row,0)"
							:disabled="!isAuth('merchantList:updateDeng')" style="margin: 5px;">关灯</el-button>
						<el-button size="mini" type="danger" plain @click="liveBtn(scope.row)"
							style="margin: 5px;">直播</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="merch-income-page__pagination">
				<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="shopData.totalCount">
				</el-pagination>
			</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="台球馆订单" name="order">
			<div class="nf-table-card merch-income-page__table-card">
			<el-table v-loading="tableDataLoading" :data="orderData.list">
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
						<span style="color: #ff3530;cursor: pointer;"
							@click="updates(scope.row.userId)">{{scope.row.payUserName ? scope.row.payUserName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="vip.vipName" label="会员等级" width="80">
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
						<span
							style="color: #f56c6c;cursor: pointer;">{{scope.row.couponMoney?scope.row.couponMoney:'0' }}元</span>
					</template>
				</el-table-column>
				<el-table-column prop="vipMoney" label="会员优惠金额">
					<template slot-scope="scope">
						<span
							style="color: #f56c6c;cursor: pointer;">{{scope.row.vipMoney?scope.row.vipMoney:'0' }}元</span>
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
				<!-- <el-table-column fixed="right" label="操作" width="100">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="orderDetails(scope.row.ordersNo)">详情
						</el-button>
					</template>
				</el-table-column> -->
			</el-table>
			<div class="merch-income-page__order-summary">本页累计交易统计：{{totalMoney.toFixed(2)}}元</div>
			<div class="merch-income-page__pagination">
				<el-pagination @size-change="handleSizeChange3" @current-change="handleCurrentChange3"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="orderData.totalCount">
				</el-pagination>
			</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="已发布优惠券" name="issue">
			<div class="nf-table-card merch-income-page__table-card">
			<el-table v-loading="tableDataLoading" :data="issueData.content">
				<el-table-column prop="couponIssueId" label="id" width="80">
				</el-table-column>
				<el-table-column prop="type" label="券类型">
					<template slot-scope="scope">
						<span v-if="scope.row.couponType == 1">优惠券</span>
						<span v-if="scope.row.couponType == 2">实物</span>
					</template>
				</el-table-column>
				<el-table-column prop="tearoom.tearoomName" label="台球馆名称" width="200">
				</el-table-column>
				<el-table-column prop="goodsList.goodsName" label="台球馆名称" width="200">
					<template slot-scope="scope">
						<div v-if="scope.row.goodsList">
							<span v-for="(item,index) in scope.row.goodsList" :key="index">
								{{item.goodsName}};
							</span>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="couponName" label="优惠券名称" width="200">
				</el-table-column>
				<el-table-column prop="issueNumber" label="发布数量">
				</el-table-column>
				<el-table-column prop="remainNumber" label="剩余数量">
				</el-table-column>
				<el-table-column prop="hour" label="使用时长">
				</el-table-column>
				<el-table-column prop="validDay" label="有效期限(天)">
				</el-table-column>
				<el-table-column prop="teamRule" label="使用规则" width="200">
				</el-table-column>
				<el-table-column prop="buyRule" label="购买须知" width="200">
				</el-table-column>
				<el-table-column label="状态">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.status" @change="change(scope.row.couponIssueId,scope.row.status)"
							:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="150">
				</el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="danger" :disabled="!isAuth('couponissue:delete')"
							@click="shopdeletes(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>

			</el-table>
			<div class="merch-income-page__pagination">
				<el-pagination @size-change="handleSizeChange6" @current-change="handleCurrentChange6"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="issueData.totalElements">
				</el-pagination>
			</div>
			</div>
			<el-dialog title="发布优惠券" :visible.sync="dialogFormVisible8" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">优惠券类型：</span>
					<el-radio-group v-model="typeClass" @change="coupouClick()">
						<el-radio :label="1">团购券</el-radio>
						<el-radio :label="2">积分兑换券</el-radio>
						<el-radio :label="3">新人优惠券</el-radio>
					</el-radio-group>
				</div>
				<el-table-column prop="type" label="优惠券类型">
					<template slot-scope="scope">
						<!-- <span v-if="scope.row.type == 1">团购券</span> -->
						<span v-if="scope.row.type == 2">优惠券</span>
						<span v-if="scope.row.type == 3">实物</span>
					</template>
				</el-table-column>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">选择优惠券：</span>
					<el-select v-model="couponId" filterable placeholder="请选择优惠券" style="width:50%;"
						@change="shopClick()">
						<el-option v-for="item in coupouData.content" :key="item.couponId" :label="item.couponName"
							:value="item.couponId">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">选择台球馆：</span>
					<el-checkbox-group v-model="goods_ids" style="display: inline-block;">
						<el-checkbox v-for="(item,index) in goods_list" :key="index"
							:label="item.goodsId">{{item.goodsName}}</el-checkbox>
					</el-checkbox-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">是否限量：</span>
					<el-radio-group v-model="isLimit">
						<el-radio :label="1">限量</el-radio>
						<el-radio :label="2">不限量</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;" v-if="isLimit==1">
					<span style="width: 200px;display: inline-block;text-align: right;">发布数量：</span>
					<el-input style="width:50%;" v-model="issueNumber" type="number" :min="0" placeholder="请输入发布数量">
					</el-input>
				</div>

				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">状态：</span>
					<el-radio-group v-model="status">
						<el-radio :label="1">开启</el-radio>
						<el-radio :label="2">关闭</el-radio>
					</el-radio-group>
				</div>

				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">使用规则：</span>
					<el-input style="width:50%;" v-model="teamRule" type="textarea" :rows="3" placeholder="请输入使用规则">
					</el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">购买须知：</span>
					<el-input style="width:50%;" v-model="buyRule" type="textarea" :rows="3" placeholder="请输入购买须知">
					</el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible8 = false">取 消</el-button>
					<el-button type="primary" @click="issueNoticeTo()">确 定</el-button>
				</div>
			</el-dialog>
			<el-dialog title="修改" :visible.sync="dialogFormVisible9" center>
				<el-form :model="formissue">
					<el-form-item label="状态：" :label-width="formLabelWidth">
						<el-radio-group v-model="formissue.status">
							<el-radio :label="1">开启</el-radio>
							<el-radio :label="2">关闭</el-radio>
						</el-radio-group>
					</el-form-item>
					<el-form-item label="限量：" :label-width="formLabelWidth">
						<el-radio-group v-model="formissue.isLimit">
							<el-radio :label="1">限量</el-radio>
							<el-radio :label="2">不限量</el-radio>
						</el-radio-group>
					</el-form-item>
				</el-form>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible9 = false">取 消</el-button>
					<el-button type="primary" @click="amendNoticeTo()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tab-pane>
		<el-tab-pane label="优惠券领取记录" name="record">
			<div class="nf-table-card merch-income-page__table-card">
			<el-table v-loading="tableDataLoading" :data="recordData.content">
				<el-table-column prop="couponUserId" label="id" width="80">
				</el-table-column>
				<el-table-column prop="platformType" label="优惠券平台">
					<template slot-scope="scope">
						<span v-if="scope.row.platformType==1">美团</span>
						<span v-else-if="scope.row.platformType==2">抖音</span>
						<span v-else>-</span>
					</template>
				</el-table-column>
				<el-table-column prop="type" label="优惠券类型">
					<template slot-scope="scope">
						<!-- <span v-if="scope.row.type == 1">团购券</span> -->
						<span v-if="scope.row.type == 2">优惠券</span>
						<span v-if="scope.row.type == 3">实物</span>
					</template>
				</el-table-column>
				<el-table-column prop="tearoom.tearoomName" label="台球馆名称">
				</el-table-column>
				<el-table-column prop="couponName" label="优惠券名称" width="150">
				</el-table-column>
				<el-table-column prop="nickName" label="用户昵称">
					<template slot-scope="scope">
						<span style="color: #ff3530;cursor: pointer;"
							@click="updatesUser(scope.row.userId)">{{scope.row.nickName ? scope.row.nickName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="hour" label="使用时长(小时)">
				</el-table-column>
				<el-table-column prop="minHour" label="最低使用时长(小时)">
				</el-table-column>
				<el-table-column prop="failureTime" label="有效期限(天)">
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
			<div class="merch-income-page__pagination">
				<el-pagination @size-change="handleSizeChange7" @current-change="handleCurrentChange7"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="recordData.totalElements">
				</el-pagination>
			</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="开台时长统计" name="kaitaishichang">
			<div class="nf-table-card merch-income-page__table-card">
			<el-row :gutter="12" class="merch-income-page__kpi-row">
				<el-col :xs="12" :sm="12" :md="6" v-for="(item,index) in ktsctjData" :key="index">
					<div class="merch-income-page__kpi-card merch-income-page__kpi-card--tall">
						<div class="merch-income-page__kpi-icon merch-income-page__kpi-icon--info"><i class="el-icon-time"></i></div>
						<div class="merch-income-page__kpi-body">
							<div class="merch-income-page__kpi-label">{{item.goodsName}}</div>
							<div class="merch-income-page__kpi-sub">时长：<span>{{item.sumSecond?item.sumSecond:0}}</span></div>
							<div class="merch-income-page__kpi-value">收益：<span>{{item.sumMoney?item.sumMoney:0 | numFilter}}</span>元</div>
						</div>
					</div>
				</el-col>
			</el-row>
			</div>
		</el-tab-pane>
		<!-- <el-tab-pane label="验券列表" name="yanquan">
			<div style="display: inline-block;">
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document"
					@click="selectDh">刷新</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="recordDataDh.list">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户昵称">
					<template slot-scope="scope">
						<span style="color: #13ce66;cursor: pointer;"
							@click="updatesUser(scope.row.userId)">{{scope.row.userName}}</span>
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
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeY" @current-change="handleCurrentChangeY"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="recordDataDh.totalCount">
				</el-pagination>
			</div>
		</el-tab-pane>
		<el-tab-pane label="台球馆评价" name="pingjia">
			<div style="margin:2% 0;display: inline-block;">
				<span>评价状态：</span>
				<el-select v-model="scoreType" placeholder="请选择评价状态" style="width:150px;"
					@change="refreshPj(scoreType)">
					<el-option v-for="item in scoreTypes" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="refreshPj">刷新
				</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="tableDataPj.list">
				<el-table-column prop="commentId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="昵称">
					<template slot-scope="scope">
						<div v-if="scope.row.userName">
							<span style="color: #ff3530;cursor: pointer;"
								@click="updatesUser(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="头像">
					<template slot-scope="scope">
						<div v-if="scope.row.avatar">
							<img :src="scope.row.avatar" alt="" width="60" height="60">
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="content" label="评论内容" width="180">
				</el-table-column>
				<el-table-column prop="score" label="评分">
					<template slot-scope="scope">
						<span>{{scope.row.score?scope.row.score:'暂无评分'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180">
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangePj" @current-change="handleCurrentChangePj"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="tableDataPj.totalCount">
				</el-pagination>
			</div>
		</el-tab-pane> -->
		<!-- <el-tab-pane label="保洁管理" name="baojie">
			<div style="display: inline-block;">
				<el-button style='margin-left:15px;' :disabled="!isAuth('merchantList:add')" size="mini" type="primary"
					icon="document" @click="userselect">添加</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="refreshBj">刷新
				</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="baojieData.list">
				<el-table-column prop="userId" fixed label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="age" label="年龄">
				</el-table-column>
				<el-table-column prop="sex" label="性别">
					<template slot-scope="scope">
						<span>{{scope.row.sex==1 ? '男' : '女'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="120" style="line-height: 33px;">
					<template slot-scope="scope">
						<el-button size="mini" type="danger" @click="deleteqBj(scope.row)"
							:disabled="!isAuth('merchantList:delete')" style="margin: 5px;">删除</el-button>

					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeBj" @current-change="handleCurrentChangeBj"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="baojieData.totalCount">
				</el-pagination>
			</div>
		</el-tab-pane> -->

		<el-dialog title="开关管理" :visible.sync="dialogFormVisible10" center>
			<el-form :model="switchq">
				<el-form-item>
					<el-table :data="gridData" border height="300">
						<el-table-column property="name" label="菜单名称"></el-table-column>
						<el-table-column property="menusstate" label="开关设置">
							<template slot-scope="scope">
								<el-switch active-text="开" inactive-text="关" active-color="#13ce66"
									inactive-color="#ff4949" active-value='1' inactive-value='0'
									v-model="scope.row.menusstate" @change="changeswitchq(scope.$index,scope.row)">
								</el-switch>
							</template>
						</el-table-column>
					</el-table>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible10 = false">取 消</el-button>
				<el-button type="primary" @click="switchamendNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="修改台球桌状态" :visible.sync="dialogFormVisibleCs" center width="80%">
			<div>
				<span style="width: 200px;display: inline-block;text-align: right;">状态：</span>
				<el-radio-group v-model="types">
					<el-radio :label="1">上架</el-radio>
					<el-radio :label="2">暂停使用</el-radio>
					<!-- <el-radio :label="3">清洁中</el-radio>
					<el-radio :label="4">维护中</el-radio>
					<el-radio :label="5">已打烊</el-radio> -->
				</el-radio-group>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleCs = false">取 消</el-button>
				<el-button type="primary" @click="change()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 修改金额 -->
		<el-dialog title="修改金额" :visible.sync="dialogFormVisibleQb" center>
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
				<el-button @click="dialogFormVisibleQb = false">取 消</el-button>
				<el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 结算金额 -->
		<el-dialog title="结算金额" :visible.sync="dialogFormVisibleJs" center>

			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
				<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
					placeholder="请输入金额"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleJs = false">取 消</el-button>
				<el-button type="primary" @click="StairNoticeTo2()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 台球馆数据 -->
		<el-dialog title="台球桌数据" :visible.sync="dialogFormVisibleCssj" center width="70%">


			<div style="font-size: 18px;margin: 10px 20px;font-weight: 600;color: #999;">日数据</div>
			<el-date-picker style="width: 160px;margin-left: 10px;" v-model="info.stockDate" align="right" type="date"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择时间" @change="timeDateR">
			</el-date-picker>
			<el-row v-loading="tableDataLoadingR">
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">总收益</div>
							<div class="text_color"><span>{{incomeR.money?incomeR.money:0 | numFilter}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">订单数</div>
							<div class="text_color"><span>{{incomeR.count?incomeR.count:0}}</span>单
							</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<div style="font-size: 18px;margin: 10px 20px;font-weight: 600;color: #999;">周数据</div>
			<!-- <el-date-picker style="width: 160px;margin-left: 10px;" v-model="value1" align="right" type="week"
        format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择时间" @change="timeDateZ">
      </el-date-picker> -->
			<el-date-picker v-model="value1" type="daterange" range-separator="至" start-placeholder="开始日期"
				end-placeholder="结束日期" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择时间"
				@change="timeDateZ" :picker-options="pickerOptions">
				<!-- :disabled-date="disabledDateFn" @calendar-Change="calendarChange" -->
			</el-date-picker>
			<el-row v-loading="tableDataLoadingZ">
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">总收益</div>
							<div class="text_color">
								<span>{{incomeZ.money?incomeZ.money:0 | numFilter}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">订单数</div>
							<div class="text_color">
								<span>{{incomeZ.count?incomeZ.count:0}}</span>单
							</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<div style="font-size: 18px;margin: 10px 20px;font-weight: 600;color: #999;">月数据</div>
			<el-date-picker style="width: 160px;margin-left: 10px;" v-model="info.stockDate" align="right" type="month"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择时间" @change="timeDateY">
			</el-date-picker>
			<el-row v-loading="tableDataLoadingY">
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">总收益</div>
							<div class="text_color"><span>{{incomeY.money?incomeY.money:0 | numFilter}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">订单数</div>
							<div class="text_color"><span>{{incomeY.count?incomeY.count:0}}</span>单
							</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<div style="font-size: 18px;margin: 10px 20px;font-weight: 600;color: #999;">年数据</div>
			<el-date-picker style="width: 160px;margin-left: 10px;" v-model="info.stockDate" align="right" type="year"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择时间" @change="timeDateN">
			</el-date-picker>
			<el-row v-loading="tableDataLoadingN">
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">总收益</div>
							<div class="text_color">
								<span>{{incomeN.money?incomeN.money:0 | numFilter}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="12" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">订单数</div>
							<div class="text_color">
								<span>{{incomeN.count?incomeN.count:0}}</span>单
							</div>
						</div>
					</div>
				</el-col>
			</el-row>

		</el-dialog>
		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center width="80%">
			<div style="margin:2% 0;display: inline-block;">
				<span>手机号：</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
					v-model="phone1"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				<span>昵称：</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
					v-model="nickName2"></el-input>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" plain icon="document"
					@click="userclose">
					重置
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.list" v-if="indexType==1">
				<el-table-column prop="userId" fixed label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="age" label="年龄">
				</el-table-column>
				<el-table-column prop="sex" label="性别">
					<template slot-scope="scope">
						<span>{{scope.row.sex==1 ? '男' : '女'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right'>
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="confirm(scope.row)" v-if="activeName=='first'">确定
						</el-button>
						<el-button size="mini" type="primary" @click="confirmBj(scope.row)"
							v-if="activeName=='baojie'&&!scope.row.tearoomId">确定添加
						</el-button>
					</template>
				</el-table-column>
			</el-table>

			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[5, 10, 15, 20]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisibleYg" center width="80%">
			<div style="margin:2% 0;display: inline-block;">
				<span>手机号：</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
					v-model="phone1"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				<span>昵称：</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
					v-model="nickName2"></el-input>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" plain icon="document"
					@click="userclose">
					重置
				</el-button>
				<el-button style='margin:0 0 20px 20px;' size="mini" type="warning" icon="document" @click="userClcik()"
					:disabled="checkBoxData.length <= 0">
					确定选择用户
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.list" @selection-change="changeFun">
				<el-table-column type="selection">
				</el-table-column>
				<el-table-column prop="userId" fixed label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="age" label="年龄">
				</el-table-column>
				<el-table-column prop="sex" label="性别">
					<template slot-scope="scope">
						<span>{{scope.row.sex==1 ? '男' : '女'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[5, 10, 15, 20]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 店铺二维码 -->
		<el-dialog :visible.sync="dialogFormVisible2" center title="台球桌二维码">
			<div>
				<img :src="erweimaImg" style="width: 50%;margin-left: 25%;" />
				<div style="text-align: center;margin-top: 20px;">
					<el-button type="primary" @click="chakan()">打开窗口查看</el-button>
					<el-button type="primary" @click="downloadImage()"><a style="color: #fff;">下载</a></el-button>
				</div>

			</div>
		</el-dialog>
		<!-- 修改金额 -->
		<el-dialog title="批量修改金额" :visible.sync="dialogFormVisibleJe" center>

			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">小时价：</span>
				<el-input style="width:50%;" v-model="hourPrice" type="number" placeholder="请输入小时价"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">分钟价：</span>
				<el-input style="width:50%;" v-model="minutePrice" type="number" placeholder="请输入分钟价"></el-input>
			</div>

			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">押金：</span>
				<el-input style="width:50%;" v-model="cashPledge" type="number" placeholder="请输入押金"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">预约金额：</span>
				<el-input style="width:50%;" v-model="subscription" type="number" placeholder="请输入预约金额"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleJe = false">取 消</el-button>
				<el-button type="primary" @click="StairNoticeToJe()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 特殊时间表 -->
		<el-dialog title="特殊时间表" :visible.sync="dialogFormVisibleTssj" center width="70%">
			<div style="margin:2% 0;text-align: right;">
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="timeclick()">
					刷新
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="timeadd()">
					添加
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.records">
				<el-table-column prop="goodsTimeId" fixed label="编号" width="80">
				</el-table-column>
				<el-table-column prop="startTime" label="开始时间">
				</el-table-column>
				<el-table-column prop="endTime" label="结束时间">
				</el-table-column>
				<el-table-column prop="hourPrice" label="小时价(元)">
				</el-table-column>
				<el-table-column prop="minutePrice" label="分钟价(元)">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="timeadd(scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" @click="timedelete(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[5, 10, 15, 20]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加、修改 时间弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisibleTs" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">开始时间：</span>
				<el-time-select v-model="startTime" :picker-options="{
				    start: '00:00',
				    step: '00:01',
				    end: '23:59'
				  }" placeholder="选择时间" style="width:50%;">
				</el-time-select>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">结束时间：</span>
				<el-time-select v-model="endTime" :picker-options="{
				    start: '00:00',
				    step: '00:01',
				    end: '23:59'
				  }" placeholder="选择时间" style="width:50%;">
				</el-time-select>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">小时价(元)：</span>
				<el-input style="width:50%;" v-model="hourPrice" type="number" placeholder="请输入小时价"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">分钟价(元)：</span>
				<el-input style="width:50%;" v-model="minutePrice" type="number" placeholder="请输入分钟价"></el-input>
			</div>

			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleTs = false">取 消</el-button>
				<el-button type="primary" @click="timeNoticeToJe()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 在线直播 -->
		<el-dialog title="直播推流" :visible.sync="dialogFormVisibleZb" center width="80%" :before-close="clonkVideo">
			<video id='aaaa' ref="videoElement" controls width="80%" style="margin: 2% 10%;"></video>
			<div slot="footer" class="dialog-footer">
				<el-button @click="clonkVideo">取 消</el-button>
			</div>
		</el-dialog>
	</el-tabs>
		</div>
	</div>
</template>
<script>
	import flvjs from 'flv.js';
	import {
		jsonp
	} from 'vue-jsonp'
	import {
		provinceAndCityData,
		regionData,
		provinceAndCityDataPlus,
		regionDataPlus,
		CodeToText,
		TextToCode
	} from 'element-china-area-data'
	const flvPlayer = null
	export default {
		name: 'FlvPlayer',
		data() {
			return {
				tableDataqqq: {},
				gridData: [{
						name: "大门开关",
						menusstate: 0,
					},
					{
						name: "台球馆开关",
						menusstate: 0,
					},
					{
						name: "电源开关",
						menusstate: 0,
					},
					{
						name: "空调开关",
						menusstate: 0,
					},
					{
						name: '茶几开关',
						menusstate: 0,
					}
				],
				dialogFormVisibleduihuan: false,
				//开关管理
				switchq: {
					gate: '',
					TeaHouse: '',
					source: '',
					airconditioning: '',
					Teatable: '',
					name: '',
					region: '',
					date1: '',
					date2: '',
					delivery: false,
					type: [],
					resource: '',
					desc: ''
				},
				sale: '',
				moneyScope: '',
				isReserve: '',
				banstatus: 0,
				store_lable: [],
				userEntityList: [],
				employeeUserIds: [],
				bq: '',
				store_lat: '',
				store_lng: '',
				size: 10,
				page: 1,
				id: '',
				title: '',
				mobile: '',
				money: '',
				orderNum: '',
				pay_order: '',
				status: 0,
				isshow: true,
				isbtn: true,
				refusedRefund: '',
				logo: '',
				storeName: '',
				openTime: '',
				closeTime: '',
				province: '',
				options: regionData,
				city: '',
				area: '',
				storeAddress: [],
				storeAddre: '请选择城市',
				img: '',
				imgs: [],
				storeId: '',
				isbtn: true,
				merchantId: '',
				shipAddress: '',
				margin_charge: '',
				shopData: {},
				baojieData: {},
				orderData: [],
				typeDatas: {},
				name: '',
				num: 1,
				price: '',
				is_obligatory: 2,
				couponName1: '',
				couponType: '',
				couponId: '',
				lessMoney: 0,
				minMoney: 0,
				validDay: 1,
				sort: 0,
				issueNumber: 1,
				isLimit: 1,
				goodsIds: '',
				userName: '',
				ordersUserName: '',
				orderType: '',
				orderTypes: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '普通订单'
					},
					{
						value: 2,
						label: '拼团订单'
					},
					{
						value: 3,
						label: '秒杀订单'
					},
					{
						value: 4,
						label: '积分订单'
					},
					{
						value: 5,
						label: '虚拟商品订单'
					},
					{
						value: 6,
						label: '商户保证金'
					}
				],
				couponform: {
					couponId: '',
					type: '',
					couponName: '',
					lessMoney: '',
					goodsIds: '',
					goodsImages: '',
					minMoney: '',
					validDay: '',
					sort: '',
					status: '',
					createTime: '',
					storeId: '',
					merchantId: '',
					storeName: ''
				},
				issueNumber: 0,
				title: '',
				goodsId: '',
				content: '',
				type: '',
				recordData: [],
				recordDataDh: {},
				way: 3,
				ways: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
				score: '',
				typeId: '',
				value: [],
				status: 0,
				statusmain: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '暂停使用'
					},
					// {
					// 	value: 3,
					// 	label: '清洁中'
					// },
					// {
					// 	value: 4,
					// 	label: '维护中'
					// },
					// {
					// 	value: 5,
					// 	label: '已打烊'
					// }
				],
				statusmain1: [{
						value: 'all',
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
						label: '已退款'
					},
					{
						value: 8,
						label: '已失效'
					},
				],
				formissue: {
					couponId: '',
					couponIssueId: '',
					couponName: '',
					createTime: '',
					endTime: '',
					isLimit: '',
					issueNumber: '',
					remainNumber: '',
					startTime: '',
					status: '',
					type: '',
					createTime: '',
					storeId: '',
					merchantId: '',
					storeName: ''
				},
				openValue: 1,
				closeValue: 0,
				withdrawData: [],
				formLabelWidth: '200px',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				dialogFormVisible4: false,
				dialogFormVisible5: false,
				dialogFormVisible6: false,
				dialogFormVisible8: false,
				dialogFormVisible9: false,
				dialogFormVisible10: false,
				couponData: [],
				issueData: [],
				totalMoney: 0,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				infoR: {
					stockDate: this.getNowTime(), //日期
				},
				infoZ: {
					stockDate: this.getNowTime(), //日期
				},
				infoY: {
					stockDate: this.getNowTime(), //日期
				},
				infoN: {
					stockDate: this.getNowTime(), //日期
				},
				startTime: '',
				endTime: '',
				tableDataYe: {},
				income: {}, //店铺收入
				incomeR: {},
				incomeZ: {},
				incomeY: {},
				incomeN: {},
				statusorder: 'all',
				typeClass: 2,
				coupouData: [],
				coupon_id: '',
				goods_list: [],
				goods_ids: [],
				dialogFormVisibleCs: false,
				types: '',
				store_money: 0,
				tableDataQb: {},
				tableDataQbL: {},
				dialogFormVisibleQb: false,
				dialogFormVisibleJs: false,

				couponName: '',

				teamRule: '',
				buyRule: '',
				goodsImages: '',
				integral: '',
				hour: '',
				minHour: '',
				tableDataPj: {},
				scoreType: '',
				scoreTypes: [{
						value: '',
						label: '全部'
					},
					{
						value: 3,
						label: '好评'
					},
					{
						value: 2,
						label: '中评'
					},
					{
						value: 1,
						label: '差评'
					}
				],
				copeType: 2,
				copeMain: [{
						value: 1,
						label: '团购券'
					},
					{
						value: 2,
						label: '积分兑换券'
					},
					{
						value: 3,
						label: '新人券'
					},

				],
				dialogFormVisibleCssj: false,
				totalRevenue: {},
				orders: {},

				userId: '',
				nickName: '',
				phone1: '',
				nickName1: '', //门店用户
				nickName2: '',
				nickName3: '', //团长用户
				userIds: {}, //用户列表
				size1: 10,
				page1: 1,
				dialogFormVisible3: false,
				dialogFormVisibleYg: false,
				tableDataLoading4: false,
				tableDataLoadingR: false,
				tableDataLoadingZ: false,
				tableDataLoadingY: false,
				tableDataLoadingN: false,
				dialogVisible: false,
				dialogFormVisible2: false,
				erweimaImg: '',
				erweimaImgName: '',
				checkBoxData: [], //多选框选择的值
				value1: '',
				timeOptionRange: '',
				pickerOptions: {
					disabledDate(time) {
						let secondNum = 60 * 60 * 24 * 7 * 1000;
						if (time) {
							if ((time.getTime() + secondNum) > (Date.now())) {
								return time.getTime() > Date.now() || time.getTime() < (time.getTime() - secondNum);
							}
							return time.getTime() > (time.getTime() + secondNum) || time.getTime() > new Date().getTime()
						}
						// return time.getTime() > new Date().getTime()
					},
					onPick(data) {
						// let secondNum = 60 * 60 * 24 * 7 * 1000;
						data.minDate.getTime()
						console.log('data', data, '----', )
					},
					firstDayOfWeek: 7,
				},
				cashPledge: '',
				hourPrice: '',
				minutePrice: '',
				subscription: '',
				keyCode: '',
				yyToken: '',
				yyId: '',
				goodsCategory: 1, //类型 1台球 2棋牌

				ktsctjData: [],
				dialogFormVisibleJe: false,
				indTy: 0,
				indTixt: '',

				dialogFormVisibleTssj: false,
				dialogFormVisibleTs: false,
				titles: '',
				goodsTimeId: '',
				startTime: '',
				endTime: '',
				hourPrice: '',
				minutePrice: '',
				wifiNo: '',
				rate:'',
				wifiPwd: '',
				indexType: 1,
				dialogFormVisibleZb: false,



			}
		},
		filters: {
			numFilter(value) {
				let realVal = ''
				if (!isNaN(value) && value !== '') {
					// 截取当前数据到小数点后两位
					realVal = parseFloat(value).toFixed(2)
				} else {
					realVal = '--'
				}
				return realVal
			},
		},
		methods: {
			// 详情跳转
			updatesUser(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}
			},
			formatDate(row) {
				let date = new Date(row['str_time'] * 1000);
				let Y = date.getFullYear() + '-';
				let M = date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) + '-' : date.getMonth() + 1 + '-';
				let D = date.getDate() < 10 ? '0' + date.getDate() + ' ' : date.getDate() + ' ';
				let h = date.getHours() < 10 ? '0' + date.getHours() + ':' : date.getHours() + ':';
				let m = date.getMinutes() < 10 ? '0' + date.getMinutes() + ':' : date.getMinutes() + ':';
				let s = date.getSeconds() < 10 ? '0' + date.getSeconds() : date.getSeconds();
				return Y + M + D + h + m + s;
			},
			formatDate2(row) {
				let date = new Date(row['end_time'] * 1000);
				let Y = date.getFullYear() + '-';
				let M = date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) + '-' : date.getMonth() + 1 + '-';
				let D = date.getDate() < 10 ? '0' + date.getDate() + ' ' : date.getDate() + ' ';
				let h = date.getHours() < 10 ? '0' + date.getHours() + ':' : date.getHours() + ':';
				let m = date.getMinutes() < 10 ? '0' + date.getMinutes() + ':' : date.getMinutes() + ':';
				let s = date.getSeconds() < 10 ? '0' + date.getSeconds() : date.getSeconds();
				return Y + M + D + h + m + s;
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
			// 修改状态弹框
			UpdateStatus(row) {
				this.goodsId = row.goodsId
				this.types = row.status
				this.dialogFormVisibleCs = true
			},
			// 上下架
			change() {
				if (this.types === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择状态',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('goods/updateGoods'),
					method: 'post',
					data: this.$http.adornData({
						'goodsId': this.goodsId,
						'status': this.types
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
						})
						this.dialogFormVisibleCs = false
						this.shopSelect()
					} else {
						this.$message({
							message: data.msg,
							type: 'success',
							duration: 1500,
						})
					}
				})
			},
			// 刷新（台球桌管理）
			refresh() {
				this.shopSelect()
			},

			handleSizeChange1(val) {
				this.size = val
				this.shopSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.shopSelect()
			},
			//订单
			handleSizeChange3(val) {
				this.size = val
				this.orderSelect()
			},
			handleCurrentChange3(val) {
				this.page = val
				this.orderSelect()
			},
			//优惠券列表
			handleSizeChange5(val) {
				this.size = val
				this.couponSelect()
			},
			handleCurrentChange5(val) {
				this.page = val
				this.couponSelect()
			},
			//已发布优惠券
			handleSizeChange6(val) {
				this.size = val
				this.published()
			},
			handleCurrentChange6(val) {
				this.page = val
				this.published()
			},
			//优惠券领取记录
			handleSizeChange7(val) {
				this.size = val
				this.record()
			},
			handleCurrentChange7(val) {
				this.page = val
				this.record()
			},
			handleSizeChangeY(val) {
				this.size = val
				this.recordDh()
			},
			handleCurrentChangeY(val) {
				this.page = val
				this.recordDh()
			},
			handleSizeChangeYe(val) {
				this.size = val
				this.dataSelectYe()
			},

			handleCurrentChangeYe(val) {
				this.page = val
				this.dataSelectYe()
			},
			handleSizeChangeYe1(val) {
				this.size = val
				this.shopSelect()
			},
			handleCurrentChangeYe1(val) {
				this.page = val
				this.shopSelect()
			},
			handleSizeChangePj(val) {
				this.size = val
				this.dataSelectPj()
			},
			handleCurrentChangePj(val) {
				this.page = val
				this.dataSelectPj()
			},
			handleSizeChange2(val) {
				this.size1 = val
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.page1 = val
				this.userClass()
			},
			handleSizeChangeBj(val) {
				this.size = val
				this.baojieSelect()
			},
			handleCurrentChangeBj(val) {
				this.page = val
				this.baojieSelect()
			},
			// 刷新
			refresh1() {
				this.couponSelect()
			},
			//搜索
			select() {
				console.log(this.value)
				if (this.value.length != 0) {
					this.value = this.value[this.value - 1]
				}
				this.shopSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.status = 0
				this.typeId = ''
				this.value = []
				this.shopSelect()
			},
			//搜索
			select1() {
				this.page = 1
				this.size = 10
				this.orderSelect()
			},
			// 重置
			cleans1() {
				this.orderType = ''
				this.orderNum = ''
				this.ordersUserName = ''
				this.statusorder = ''
				this.startTime = ''
				this.endTime = ''
				this.userName = ''

				this.orderSelect()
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
			//发布商品
			addShop(index) {
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId
				this.$router.push({
					path: '/shopPublish2',
					query: {
						storeId: storeId,
						merchantId: merchantId,
						goodsCategory: index
					}
				})
			},
			// 修改商品
			shopUpdates(index, rows) {
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId
				this.$router.push({
					path: '/shopAmend2',
					query: {
						storeId: storeId,
						merchantId: merchantId,
						id: rows.goodsId,
						goodsCategory: this.goodsCategory
					}
				});
			},
			// 日期选择
			animeDat(value) {
				this.moneySelect()
				// let vanumber = value
				// if (vanumber === 3) {
				// 	this.moneySelect()
				// 	this.orderSelect()
				// }
				// if (vanumber === 2) {
				// 	this.moneySelect()
				// 	this.orderSelect()
				// }
				// if (vanumber === 1) {
				// 	this.moneySelect()
				// 	this.orderSelect()
				// }
			},
			timeDate() {
				this.moneySelect()
				// this.orderSelect()
			},
			// 商品评价跳转
			discuss(index, rows) {
				this.$router.push({
					path: '/discuss',
					query: {
						goodsId: rows.id
					}
				});
			},
			handleClick(tab, event) {
				this.page = 1;
				this.size = 10;
				this.copeType = 2
				if (tab._props.label == '台球馆信息') {
					this.dataSelect()
				}
				if (tab._props.label == '台球馆收入') {
					this.moneySelect()
					this.shopSelect()
				}
				if (tab._props.label == '台球桌管理') {
					this.goodsCategory = 1
					this.shopSelect()
				}
				if (tab._props.label == '棋牌桌管理') {
					this.goodsCategory = 2
					this.shopSelect()
				}
				if (tab._props.label == '台球馆订单') {
					this.startTime = ''
					this.endTime = ''
					this.orderType = ''
					this.statusorder = ''
					this.orderSelect()
				}
				if (tab._props.label == '台球馆订单待退款') {
					this.startTime = ''
					this.endTime = ''
					this.statusorder = 7
					this.ordersUserName = ''
					this.orderSelect()
				}
				if (tab._props.label == '套餐配置') {
					this.couponSelect()
				}
				if (tab._props.label == '已发布优惠券') {
					this.published()

				}
				if (tab._props.label == '优惠券领取记录') {
					this.record()
				}
				if (tab._props.label == '余额明细') {
					this.dataSelectYe()
				}
				if (tab._props.label == '验券列表') {
					this.recordDh()
				}
				if (tab._props.label == '台球馆统计') {
					// this.dataSelect()
					this.qianbaoSelect()
				}
				if (tab._props.label == '台球馆评价') {
					this.dataSelectPj()
				}
				if (tab._props.label == '保洁管理') {
					this.baojieSelect()
				}
				if (tab._props.label == '开台时长统计') {
					this.startTime = ''
					this.endTime = ''
					this.kaitaishichangSelect()
				}



			},
			// 收入金额统计
			moneySelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/selectTearoomOrdersIncome'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'tearoomId': storeId,
						'flag': this.way
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.income = returnData
				})
			},
			// 获取店铺详情数据
			dataSelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('tearoom/selectTearoomById'),
					method: 'get',
					params: this.$http.adornParams({
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.logo = returnData.tearoomTitleImage
					this.storeName = returnData.tearoomName
					this.nickName1 = returnData.userName
					this.userId = returnData.userId
					this.storeAddress = []
					this.storeAddre = returnData.tearoomProvince + '/' + returnData.tearoomCity + '/' + returnData
						.tearoomDistrict
					this.province = returnData.tearoomProvince
					this.city = returnData.tearoomCity
					this.area = returnData.tearoomDistrict
					this.shipAddress = returnData.tearoomAddress
					// this.margin_charge = returnData.margin_charge
					this.score = returnData.score
					// this.merchantId = returnData.merchantId
					this.banstatus = returnData.status

					if (returnData.sales) {
						this.sale = returnData.sales
					} else {
						this.sale = 0
					}
					if (returnData.moneyScope) {
						this.moneyScope = returnData.moneyScope
					} else {
						this.moneyScope = ''
					}
					if (returnData.isReserve) {
						this.isReserve = returnData.isReserve
					} else {
						this.isReserve = 2
					}

					if (returnData.startTime) {
						this.openTime = returnData.startTime
						this.closeTime = returnData.endTime
					} else {
						this.openTime = ''
						this.closeTime = ''
					}
					this.store_lat = returnData.tearoomLatitude
					this.store_lng = returnData.tearoomLongitude
					this.storeId = returnData.tearoomId
					if (returnData.tearoomCoverImage) {
						let imgs = returnData.tearoomCoverImage.split(',')
						this.imgs = imgs;
					} else {
						this.img = returnData.tearoomCoverImage;
					}
					if (returnData.tearoomLabel) {
						this.store_lable = returnData.tearoomLabel.split(',')
					} else {
						this.store_lable = []
					}
					if (returnData.userEntityList) {
						this.userEntityList = returnData.userEntityList
					} else {
						this.userEntityList = []
					}
					if (returnData.employeeUserIds) {
						this.employeeUserIds = returnData.employeeUserIds.split(',')
					} else {
						this.employeeUserIds = []
					}


					if (returnData.cashPledge) {
						this.cashPledge = returnData.cashPledge
					} else {
						this.cashPledge = ''
					}
					if (returnData.hourPrice) {
						this.hourPrice = returnData.hourPrice
					} else {
						this.hourPrice = ''
					}
					if (returnData.minutePrice) {
						this.minutePrice = returnData.minutePrice
					} else {
						this.minutePrice = ''
					}
					if (returnData.subscription) {
						this.subscription = returnData.subscription
					} else {
						this.subscription = ''
					}
					if (returnData.keyCode) {
						this.keyCode = returnData.keyCode
					} else {
						this.keyCode = ''
					}
					if (returnData.yyToken) {
						this.yyToken = returnData.yyToken
					} else {
						this.yyToken = ''
					}
					if (returnData.yyId) {
						this.yyId = returnData.yyId
					} else {
						this.yyId = ''
					}
					if (returnData.wifiNo) {
						this.wifiNo = returnData.wifiNo
					} else {
						this.wifiNo = ''
					}
					if (returnData.wifiPwd) {
						this.wifiPwd = returnData.wifiPwd
					} else {
						this.wifiPwd = ''
					}
					
					if (returnData.rate) {
						this.rate = returnData.rate
					} else {
						this.rate = ''
					}




				})
			},
			// 添加标签
			addBq() {
				if (this.bq == '' || this.bq == ' ') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入标签名',
						type: 'warning'
					});
					return
				} else {
					console.log('this.bq', this.bq)
					this.store_lable.push(this.bq)
					this.bq = ''
				}
			},


			// 删除标签
			bqClose(index) {
				this.store_lable.splice(index, 1);
			},



			//上传成功
			handleAvatarSuccess(file, fileList) {
				console.log(file)
				this.logo = file.data
			},
			//上传成功
			handleUploadSuccess(file, fileList) {
				this.img = file.data
				this.imgs.push(this.img)
			},
			handleChange(e) {
				console.log(e)
				// this.hideUpload = fileList.length >= this.limit;
			},
			// 删除
			clear(index) {
				this.imgs.splice(index, 1);
			},
			// 详情跳转
			updatesUser(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			// 编辑
			updates() {
				this.isshow = false
				this.isbtn = false
			},
			// 取消
			cancel() {
				this.isshow = true
				this.isbtn = true
			},
			// 获取省市区
			handleChange55(value) {
				// console.log(this.$refs['cascaderAddr'].getCheckedNodes())
				console.log(this.$refs['cascaderAddr'].currentLabels)
				var value1 = this.$refs['cascaderAddr'].currentLabels
				// var value1 = this.$refs['cascaderAddr'].getCheckedNodes()
				if (value1) {
					var val2 = value1
					// var val2 = value1[0].pathLabels
					console.log('val2', val2)
					this.province = val2[0]
					this.city = val2[1]
					this.area = val2[2]

					if (this.city == '市辖区') {
						this.city = this.province
					}
				}
			},
			// 地图定位
			selectDz() {
				console.log(this.province + this.city + this.area + this.shipAddress)
				var addr = this.province + this.city + this.area + this.shipAddress //
				let that = this
				jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + addr +
					'&key=ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75&get_poi=1&output=jsonp', {
						myCustomUrlParam: 'veryNice'
					}).then(response => {
					// handle success
					console.log('response', response)
					that.store_lng = response.result.location.lng; // 经度
					that.store_lat = response.result.location.lat; // 纬度
					// that.address = response.result.title
					// that.setMap()
				}).catch(error => {
					// handle error
				}).then(() => {
					// always executed
				});
			},
			// 保存
			saveClick() {
				// if (this.cashPledge === '') {
				// 	this.$notify({
				// 		message: '押金不能为空',
				// 		type: 'warning',
				// 		duration: 1500
				// 	})
				// 	return
				// }
				// if (this.hourPrice === '') {
				// 	this.$notify({
				// 		message: '每小时价格不能为空',
				// 		type: 'warning',
				// 		duration: 1500
				// 	})
				// 	return
				// }
				// if (this.minutePrice === '') {
				// 	this.$notify({
				// 		message: '每分钟价格不能为空',
				// 		type: 'warning',
				// 		duration: 1500
				// 	})
				// 	return
				// }
				// if (this.subscription === '') {
				// 	this.$notify({
				// 		message: ' 预约价格不能为空',
				// 		type: 'warning',
				// 		duration: 1500
				// 	})
				// 	return
				// }
				// if (this.keyCode === '') {
				// 	this.$notify({
				// 		message: '设备标识码不能为空',
				// 		type: 'warning',
				// 		duration: 1500
				// 	})
				// 	return
				// }
				// if (this.yyToken === '') {
				// 	this.$notify({
				// 		message: '语音播报token不能为空',
				// 		type: 'warning',
				// 		duration: 1500
				// 	})
				// 	return
				// }
				// if (this.yyId === '') {
				// 	this.$notify({
				// 		message: '语音播报ID不能为空',
				// 		type: 'warning',
				// 		duration: 1500
				// 	})
				// 	return
				// }
				
				if (this.rate === ''||this.rate ==null) {
					this.$notify({
						message: '佣金比例不能为空',
						type: 'warning',
						duration: 1500
					})
					return
				}

				var titmes = this.openTime + '-' + this.closeTime
				this.$http({
					url: this.$http.adornUrl('tearoom/updateTearoom'),
					method: 'post',
					data: this.$http.adornParams({
						'tearoomId': this.storeId,
						'tearoomTitleImage': this.logo,
						'tearoomCoverImage': this.imgs.toString(),
						'tearoomName': this.storeName,
						'tearoomAddress': this.shipAddress,
						'tearoomLongitude': this.store_lng,
						'tearoomLatitude': this.store_lat,
						'startTime': this.openTime,
						'endTime': this.closeTime,
						'tearoomLabel': this.store_lable.toString(),
						'tearoomProvince': this.province,
						'tearoomCity': this.city,
						'tearoomDistrict': this.area,
						'score': this.score,
						'status': this.banstatus,
						'userId': this.userId,
						'cashPledge': this.cashPledge,
						'hourPrice': this.hourPrice,
						'minutePrice': this.minutePrice,
						'subscription': this.subscription,
						'keyCode': this.keyCode,
						'yyToken': this.yyToken,
						'yyId': this.yyId,
						'wifiNo': this.wifiNo,
						'wifiPwd': this.wifiPwd,
						'moneyScope': this.moneyScope,
						'employeeUserIds': this.employeeUserIds.toString(),
						'isReserve': this.isReserve,
						'rate':this.rate
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '修改成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.isshow = true
							this.isbtn = true
							this.dataSelect()
						}
					})
				})
			},
			// 获取台球馆数据
			shopSelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('goods/selectGoodsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'goodsName': this.title,
						'goodsCategory': this.goodsCategory,
						'status': this.status,
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.shopData = returnData
					this.goods_list = returnData.list
					this.tableDataqqq = returnData
				})
			},
			//更改状态
			merchClick(value) {
				let storeId = this.$route.query.storeId
				this.$http({
					url: this.$http.adornUrl('admin/storecomplain/status_store'),
					method: 'post',
					params: this.$http.adornParams({
						'store_id': storeId,
						'status': value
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
			},
			//验劵列表
			yjSelectYe() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/coupon/third_coupon_list'),
					method: 'post',
					params: this.$http.adornParams({
						'page': this.page,
						'num': this.size,
						'type': 'all',
						'store_id': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.orderData = returnData
				})
			},
			// 获取订单数据
			orderSelect() {
				let storeId = this.$route.query.storeId
				this.totalMoney = 0
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'phone': this.orderType,
						'userName': this.userName,
						'goodsName': this.ordersUserName,
						'ordersNo': this.orderNum,
						'status': this.statusorder,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.data) {
						if (data.data.data[i].payment) {
							this.totalMoney = this.totalMoney + data.data.data[i].payment * 1
							// console.log(this.totalMoney)
						}
					}
					let returnData = data.data;
					this.orderData = returnData
				})
			},
			//删除台球馆
			deleteq(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('goods/deleteGoodsById'),
						method: 'post',
						params: this.$http.adornParams({
							'goodsId': row.goodsId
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
									this.shopSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {
									this.shopSelect()
								}
							})
						}

					})
				}).catch(() => {})
			},
			//获取套餐数据
			couponSelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('product/selectProductPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'productName': '',
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.couponData = returnData
				})
			},
			// 添加优惠券弹框
			addCoupon() {
				this.type = 2
				this.status = 1
				this.couponName = ''
				this.lessMoney = ''
				this.validDay = ''
				this.minMoney = ''
				this.sort = 0
				this.dialogFormVisible5 = true
			},
			// 添加优惠券
			couponNoticeTo() {
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId
				let storeName = this.$route.query.storeName
				if (this.couponName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入套餐名称',
						type: 'warning'
					});
					return
				}
				if (Number(this.lessMoney) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入套餐现价',
						type: 'warning'
					});
					return
				}
				if (Number(this.minMoney) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入套餐原价',
						type: 'warning'
					});
					return
				}
				if (Number(this.validDay) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入使用时长',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('product/insertProduct'),
					method: 'post',
					data: this.$http.adornData({
						'productName': this.couponName,
						'productPrice': this.lessMoney,
						'productOldPrice': this.minMoney,
						'tearoomId': storeId,
						'productNum': this.validDay,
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
								this.dialogFormVisible5 = false
								this.couponSelect()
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
			// 修改弹框
			couponUpdates(index, row) {
				this.dialogFormVisible6 = true
				this.couponform.couponId = row.productId
				this.couponform.couponName = row.productName
				this.couponform.lessMoney = row.productPrice
				this.couponform.minMoney = row.productOldPrice
				this.couponform.validDay = row.productNum
				this.couponform.storeId = row.tearoomId
			},
			// 修改
			couponNoticeTo2() {
				if (this.couponform.couponName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入套餐名称',
						type: 'warning'
					});
					return
				}
				if (Number(this.couponform.lessMoney) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '套餐现价不能为空',
						type: 'warning'
					});
					return
				}
				if (Number(this.couponform.minMoney) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '套餐原价不能为空',
						type: 'warning'
					});
					return
				}
				if (Number(this.couponform.validDay) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '使用时长不能为空',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('product/updateProduct'),
					method: 'post',
					data: this.$http.adornData({
						'productId': this.couponform.couponId,
						'productName': this.couponform.couponName,
						'productPrice': this.couponform.lessMoney,
						'productOldPrice': this.couponform.minMoney,
						'productNum': this.couponform.validDay,
						'tearoomId': this.couponform.storeId,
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
								this.dialogFormVisible6 = false
								this.couponSelect()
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
			// 删除套餐
			couponDeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('product/deleteProductById'),
						method: 'post',
						params: this.$http.adornParams({
							'productId': row.productId
						})
					}).then(({
						data
					}) => {
						if (data && data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.couponSelect()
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
			// 发布优惠券弹框
			issue() {

				this.status = 1
				this.goods_ids = []
				this.couponId = ''
				this.couponName1 = ''
				this.goodsIds = ''
				this.typeClass = 2
				this.couponType = ''
				this.teamRule = ''
				this.buyRule = ''
				this.issueNumber = 0

				this.isLimit = 1
				this.dataSelectCoupon()
				this.shopSelect()
				this.dialogFormVisible8 = true
			},
			// 发布优惠券
			issueNoticeTo() {
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId
				let storeName = this.$route.query.storeName
				if (this.couponId === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择优惠券',
						type: 'warning'
					});
					return
				}
				if (this.isLimit == 1) {
					if (this.issueNumber === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入发布数量',
							type: 'warning'
						});
						return
					}
				}

				if (this.goods_ids.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择台球馆',
						type: 'warning'
					});
					return
				}

				var remainNumber = this.issueNumber
				if (this.teamRule == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入使用规则',
						type: 'warning'
					});
					return
				}
				if (this.buyRule == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入购买须知',
						type: 'warning'
					});
					return
				}


				var remainNumber = this.issueNumber
				this.$http({ // /admin/storeorder/store_release_coupon
					url: this.$http.adornUrl('selfCouponIssue/save'),
					method: 'post',
					data: this.$http.adornData({
						'couponId': this.couponId,
						'tearoomId': storeId,
						'goodsIds': this.goods_ids.toString(),
						'status': this.status,
						'type': this.typeClass,
						'teamRule': this.teamRule,
						'buyRule': this.buyRule,
						'issueNumber': this.issueNumber,
						'remainNumber': remainNumber,
						'hour': this.hour,
						'couponName': this.couponName1,
						'integral': this.integral,
						'goodsImages': this.goodsImages,
						'validDay': this.validDay,
						'isLimit': this.isLimit,
						'couponType': this.couponType,
						'minHour': this.minHour,



					})

				}).then(({
					data
				}) => {
					if (data.status == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.status = 1
								this.dialogFormVisible8 = false
								this.published()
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
			copeTypeBtn() {
				this.page = 1
				this.published()
			},
			// 已发布优惠券
			published() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('selfCouponIssue/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'size': this.size,
						'couponName': '',
						'tearoomName': '',
						'type': this.copeType,
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.issueData = returnData
				})
			},
			// 删除优惠券
			shopdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('selfCouponIssue/delete'),
						method: 'get',
						params: this.$http.adornParams({
							'id': row.couponIssueId
						})
					}).then(({
						data
					}) => {
						if (data && data.status == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.published()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.published()
								}
							})
						}
					})
				}).catch(() => {})
			},
			// 修改已发布优惠券
			amendcoupon(index, row) {
				console.log(row)
				this.dialogFormVisible9 = true
				this.formissue.couponId = row.coupon_id
				this.formissue.couponIssueId = row.coupon_issue_id
				this.formissue.couponName = row.coupon_name
				this.formissue.createTime = row.create_time
				this.formissue.storeId = row.store_id
				this.formissue.storeName = row.store_name
				this.formissue.endTime = row.end_time
				this.formissue.isLimit = row.is_limit
				this.formissue.issueNumber = row.issue_number
				this.formissue.remainNumber = row.remain_number
				this.formissue.startTime = row.start_time
				this.formissue.status = row.status
				this.formissue.type = row.type
			},
			// 修改已发布优惠券
			amendNoticeTo() {
				if (this.formissue.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择状态',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/coupon/edit_fabu_coupon'),
					method: 'post',
					data: this.$http.adornData({
						// 'couponId': this.formissue.couponId,
						'fabu_coupon_id': this.formissue.couponIssueId,
						// 'startTime': this.formissue.startTime,
						// 'couponName': this.formissue.couponName,
						// 'storeId': this.formissue.storeId,
						// 'merchantId': this.formissue.merchantId,
						// 'storeName': this.formissue.storeName,
						// 'endTime': this.formissue.endTime,
						// 'issueNumber': this.formissue.issueNumber,
						// 'remainNumber': this.formissue.issueNumber,
						'is_limit': this.formissue.isLimit,
						'status': this.formissue.status,
						// 'type': this.formissue.type,
						// 'createTime': this.formissue.createTime
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dialogFormVisible9 = false
							this.published()
						}
					})
				})
			},
			// 查询
			select3() {
				this.page = 1
				this.record()
			},
			// 重置
			cleans3() {
				this.page = 1
				this.couponName = ''
				this.record()
			},
			// 刷新
			refresh3() {
				this.page = 1
				this.record()
			},
			//获取已发布优惠券数据
			record() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('selfCouponUser/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'size': this.size,
						'couponName': this.couponName,
						'type': this.copeType,
						'nickName': '',
						'tearoomId': storeId

					})

				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.recordData = returnData
				})
			},
			// 查询
			selectDh() {
				this.recordDh()
			},
			// 重置
			cleansDh() {
				this.couponName = ''
				this.recordDh()
			},
			recordDh() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByType'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'state': 100,
						'tearoomId': storeId
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.recordDataDh = returnData
				})
			},

			// 导出
			exportBtn() {
				// if (this.endTime == '') {
				// 	this.endTime = this.info.stockDate
				// }
				// if (this.startTime == '') {
				// 	this.startTime = this.info2.stockDate2
				// }
				var endTime = this.endTime
				if (this.endTime != '') {
					endTime = this.endTime + " 23:59:59"
				}
				let storeId = this.$route.query.storeId
				this.$http({
					url: this.$http.adornUrl('orders/listExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						'orderNum': this.orderNum,
						'status': this.status,
						'storeId': storeId,
						'orderType': this.orderType,
						'startTime': this.startTime,
						'endTime': endTime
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
			exportBtnH() {
				let storeId = this.$route.query.storeId
				var endTime = this.endTime
				if (this.endTime != '') {
					endTime = this.endTime + " 23:59:59"
				}
				this.$http({
					url: this.$http.adornUrl('orders/listExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						'orderNum': this.orderNum,
						'status': this.status,
						'title': this.title,
						'storeId': storeId,
						'mobile': this.mobile,
						'isExpress': this.isExpress,
						'orderType': this.orderType,
						'startTime': this.startTime,
						'endTime': endTime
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
			// 余额明细
			dataSelectYe() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/storecomplain/store_money_wallet'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'num': this.size,
						'store_id': storeId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataYe = returnData
				})
			},
			// 优惠券上下架
			changeYhq(id, type) {
				let types = type
				this.$http({
					url: this.$http.adornUrl('admin/coupon/edit_fabu_coupon'),
					method: 'post',
					params: this.$http.adornParams({
						'fabu_coupon_id': id,
						'status': types
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
						})
						this.published()
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
						})
						this.published()
					}
				})
			},
			// 获取优惠券
			dataSelectCoupon() {
				this.$http({
					url: this.$http.adornUrl('selfCoupon/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'size': this.size,
						'type': this.typeClass,
						'status': '',
						'couponName': ''
					})
					// url: this.$http.adornUrl('admin/coupon/coupon_list'),
					// method: 'post',
					// params: this.$http.adornParams({
					// 	'page': 1,
					// 	'num': 100,
					// 	'type': this.typeClass,
					// 	'status': '',
					// 	'coupon_name': ''
					// })
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.coupouData = returnData
				})
			},
			shopClick() {
				for (var i in this.coupouData.content) {
					if (this.couponId == this.coupouData.content[i].couponId) {
						this.couponName1 = this.coupouData.content[i].couponName
						this.goodsImages = this.coupouData.content[i].goodsImages
						this.lessMoney = this.coupouData.content[i].lessMoney
						this.validDay = this.coupouData.content[i].validDay
						this.hour = this.coupouData.content[i].hour
						this.minMoney = this.coupouData.content[i].minMoney
						this.integral = this.coupouData.content[i].integral
						this.couponType = this.coupouData.content[i].couponType
						this.minHour = this.couponData[i].minHour

					}
				}
			},
			coupouClick() {
				this.dataSelectCoupon()
				this.couponId = ''
			},
			// 钱包明细
			qianbaoSelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true

				// 获取店铺收益
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersMoneyByTearoomId'),
					method: 'get',
					params: this.$http.adornParams({
						'tearoomId': storeId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.totalRevenue = returnData
				})
				// 获取商家订单数量
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersStatusListByTearoomId'),
					method: 'get',
					params: this.$http.adornParams({
						'tearoomId': storeId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.orders = returnData
				})

				if (this.userId) {
					// 获取商家钱包
					this.$http({
						url: this.$http.adornUrl('Details/selectMyMoney'),
						method: 'get',
						params: this.$http.adornParams({
							'userId': this.userId,
						})
					}).then(({
						data
					}) => {
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableDataQb = returnData
					})
				}
				// 钱包明细
				this.$http({
					url: this.$http.adornUrl('Details/selectShopUserMoneyDetailsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': this.userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataQbL = returnData
				})
			},
			// 不可提现金额充值
			rechargenone() {
				this.type = ''
				this.money = ''
				this.dialogFormVisibleQb = true
			},
			StairNoticeTo1() {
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
				let storeId = this.$route.query.storeId
				this.$http({
					url: this.$http.adornUrl('Details/updateShopMoney'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'userId': this.userId,
						'type': this.type,
						'money': this.money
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
								this.qianbaoSelect()
							}
						})
						this.dialogFormVisibleQb = false
					} else {
						this.$message.error(data.msg)
					}

				})
			},
			// 结算金额
			rechargenone2() {
				this.money = ''
				this.dialogFormVisibleJs = true
			},
			StairNoticeTo2() {

				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入金额',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl('Details/cashShopMoney'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'userId': this.userId,
						'money': this.money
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
								this.qianbaoSelect()
							}
						})
						this.dialogFormVisibleJs = false
					} else {
						this.$message.error(data.msg)
					}

				})
			},
			// 获取评价数据
			dataSelectPj() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('comment/selectCommentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'tearoomId': storeId,
						'score': this.scoreType,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableDataPj = returnData
				})
			},
			refreshPj() {
				this.page = 1
				this.dataSelectPj()
			},
			// 台球馆数据详情弹框
			shopDels(row) {
				this.goodsId = row.goodsId
				this.dataSelectCssjR()
				this.dataSelectCssjZ()
				this.dataSelectCssjY()
				this.dataSelectCssjN()
				this.dialogFormVisibleCssj = true
			},
			// 台球馆日数据
			dataSelectCssjR() {
				this.tableDataLoadingR = true
				this.$http({
					url: this.$http.adornUrl('orders/selectTearoomOrdersByGoodsIdAndTime'),
					method: 'get',
					params: this.$http.adornParams({
						'goodsId': this.goodsId,
						'time': this.info.stockDate,
						'flag': 1
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingR = false
					let returnData = data.data
					this.incomeR = returnData
				})
			},
			// 台球馆周数据
			dataSelectCssjZ() {
				this.tableDataLoadingZ = true
				if (this.value1.length == 0) {
					var endTime = this.info.stockDate
					const start = new Date();
					start.setTime(start.getTime() - 3600 * 1000 * 24 * 7);

					var year = start.getFullYear() //得到年份
					var month = start.getMonth() //得到月份
					var date = start.getDate() //得到日期
					month = month + 1
					month = month.toString().padStart(2, '0')
					date = date.toString().padStart(2, '0')
					var defaultDate = `${year}-${month}-${date}`

					var times = defaultDate
				} else {
					var times = this.value1[0]
					var endTime = this.value1[1]

				}
				this.$http({
					url: this.$http.adornUrl('orders/selectTearoomOrdersByGoodsIdAndTime'),
					method: 'get',
					params: this.$http.adornParams({
						'goodsId': this.goodsId,
						'time': times,
						'endTime': endTime,
						'flag': 4
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingZ = false
					let returnData = data.data
					this.incomeZ = returnData
				})
			},
			// 台球馆月数据
			dataSelectCssjY() {
				this.tableDataLoadingY = true
				this.$http({
					url: this.$http.adornUrl('orders/selectTearoomOrdersByGoodsIdAndTime'),
					method: 'get',
					params: this.$http.adornParams({
						'goodsId': this.goodsId,
						'time': this.info.stockDate,
						'flag': 2
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingY = false
					let returnData = data.data
					this.incomeY = returnData
				})
			},
			// 台球馆年数据
			dataSelectCssjN() {
				this.tableDataLoadingN = true
				this.$http({
					url: this.$http.adornUrl('orders/selectTearoomOrdersByGoodsIdAndTime'),
					method: 'get',
					params: this.$http.adornParams({
						'goodsId': this.goodsId,
						'time': this.info.stockDate,
						'flag': 3
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingN = false
					let returnData = data.data
					this.incomeN = returnData
				})
			},
			timeDateR() {
				this.dataSelectCssjR()
			},
			timeDateZ() {
				console.log('value1', this.value1)
				this.dataSelectCssjZ()
			},

			timeDateY() {
				this.dataSelectCssjY()
			},
			timeDateN() {
				this.dataSelectCssjN()
			},


			// 获取用户列表弹框
			userselect() {
				this.indexType = 1
				this.dialogFormVisible3 = true
				this.page1 = 1
				this.phone1 = ''
				this.nickName2 = ''
				this.userClass()
			},
			// 获取用户列表
			userClass() {
				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'userName': this.nickName2,
						'inviterCode': '',
						'startTime': '',
						'endTime': '',
						'isAuthentication': '',
						'phone': this.phone1
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 查询用户列表
			userclick() {
				this.page1 = 1
				this.userClass()
			},
			// 重置用户列表数据
			userclose() {
				this.phone1 = ''
				this.nickName2 = ''
				this.userClass()
			},
			// 确定用户
			confirm(row) {
				this.userId = row.userId
				this.nickName1 = row.userName
				this.dialogFormVisible3 = false
			},
			// 获取保洁数据
			baojieSelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.baojieData = returnData
				})
			},
			// 确认选择保洁
			confirmBj(row) {
				let storeId = this.$route.query.storeId
				this.$http({
					url: this.$http.adornUrl('user/updateTearoomUser'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'userId': row.userId,
						'tearoomId': storeId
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
								this.baojieSelect()
								this.dialogFormVisible3 = false
							}
						})
					} else {
						this.$message.error(data.msg)
					}

				})
			},
			refreshBj() {
				this.page = 1
				this.baojieSelect()
			},
			// 删除保洁
			deleteqBj(row) {
				this.$confirm(`确定删除此保洁?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('user/updateTearoomUser'),
						method: 'post',
						// data: this.$http.adornData({
						params: this.$http.adornParams({
							'userId': row.userId,
							'tearoomId': ''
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
									this.baojieSelect()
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
			// 查看二维码
			erweima(row) {
				this.dialogFormVisible2 = true
				let storeId = this.$route.query.storeId
				this.erweimaImg = this.$http.adornUrl('app/invite/mpCreateQr?invitationCode=' + storeId + ',' + row
					.goodsId + '&page=pages/index/order')
			},
			chakan() {

				window.open(this.erweimaImg, '_blank');
			},
			downloadImage(e) {
				let hreLocal = "";
				hreLocal = this.erweimaImg;
				this.downloadByBlob(hreLocal, this.erweimaImgName)

			},
			downloadByBlob(url, name) {
				let image = new Image()
				image.setAttribute('crossOrigin', 'anonymous')
				image.src = url
				image.onload = () => {
					let canvas = document.createElement('canvas')
					canvas.width = image.width
					canvas.height = image.height
					let ctx = canvas.getContext('2d')
					ctx.drawImage(image, 0, 0, image.width, image.height)
					canvas.toBlob((blob) => {
						let url = URL.createObjectURL(blob)
						this.download(url, name)
						// 用完释放URL对象
						URL.revokeObjectURL(url)
					})
				}
			},
			download(href, name) {
				let eleLink = document.createElement('a')
				eleLink.download = name
				eleLink.href = href
				eleLink.click()
				eleLink.remove()
				this.$message({
					message: '下载完成！',
					type: 'success',
					duration: 1500,
					onClose: () => {}
				})
				this.shopSelect()

			},
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			// 批量下载
			transferClcik(index, id) {

				var ids = id ? [id] : this.checkBoxData.map(item => {

					return item.id
				})
				var names = this.checkBoxData.map(item => {
					return item.goodsName
				})

				for (var i in ids) {

					this.erweimaImg = this.$http.adornUrl('invite/mpCreateQr?relation=' + ids[i] +
						'&page=my/cabinet/cabinet')
					this.erweimaImgName = names[i]
					this.downloadImage()
				}
				this.checkBoxData = []
			},
			//开灯
			kaideng(row, index) {
				this.$confirm(`确定要开灯?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('room/lightControl'),
						method: 'get',
						params: this.$http.adornParams({
							'goodsId': row.goodsId,
							'status': index,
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
									this.shopSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {
									this.shopSelect()
								}
							})
						}

					})
				}).catch(() => {})
			},
			// 开台时长统计
			kaitaishichangSelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersGoodsHourByTearoomId'),
					method: 'get',
					params: this.$http.adornParams({
						'startTime': this.startTime,
						'endTime': this.endTime,
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.ktsctjData = returnData
				})
			},
			//搜索
			select4() {
				this.kaitaishichangSelect()
			},
			// 批量修改价格 弹框
			jiageClcik() {
				this.hourPrice = ''
				this.minutePrice = ''
				this.subscription = ''
				this.cashPledge = ''
				this.dialogFormVisibleJe = true

			},
			// 批量修改金额
			StairNoticeToJe(id) {
				var ids = id ? [id] : this.checkBoxData.map(item => {
					return item
				})
				console.log('ids', ids)
				this.indTy = ids.length
				for (var i in ids) {
					ids[i].hourPrice = this.hourPrice
					ids[i].minutePrice = this.minutePrice
					ids[i].subscription = this.subscription
					ids[i].cashPledge = this.cashPledge
					this.$http({
						url: this.$http.adornUrl("goods/updateGoods "),
						method: "post",
						data: this.$http.adornData(ids[i])
					}).then(({
						data
					}) => {
						if (data.code == 0) {


						} else {
							this.indTixt = data.msg
							this.$notify({
								title: '提示',
								duration: 1800,
								message: this.indTixt,
								type: 'error'
							})
						}

					})
					if (this.indTy === (Number(i) + 1)) {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '操作成功',
							type: 'warning'
						})
						this.dialogFormVisibleJe = false
						this.checkBoxData = []
						this.shopSelect()
					}
				}

			},
			// 特殊时间段 配置弹框
			discussTime(row) {
				this.goodsId = row.goodsId
				this.page1 = 1
				this.timeClass()
				this.dialogFormVisibleTssj = true
			},
			timeclick() {
				this.page1 = 1
				this.timeClass()
			},
			timeClass() {
				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('goodsTime/selectGoodsTimeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'goodsId': this.goodsId,
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 添加、修改 时间弹框
			timeadd(row) {
				if (row) {
					this.titles = '修改'
					this.goodsTimeId = row.goodsTimeId
					this.startTime = row.startTime
					this.endTime = row.endTime
					this.hourPrice = row.hourPrice
					this.minutePrice = row.minutePrice
				} else {
					this.titles = '添加'
					this.goodsTimeId = ''
					this.startTime = ''
					this.endTime = ''
					this.hourPrice = ''
					this.minutePrice = ''
				}
				this.dialogFormVisibleTs = true
			},
			timeNoticeToJe() {
				if (this.startTime === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '开始时间不能为空',
						type: 'warning'
					});
					return
				}
				if (this.endTime === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '结束时间不能为空',
						type: 'warning'
					});
					return
				}
				if (this.hourPrice === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '小时价不能为空',
						type: 'warning'
					});
					return
				}
				if (this.minutePrice === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '分钟价不能为空',
						type: 'warning'
					});
					return
				}
				if (this.titles == '添加') {
					var url = 'goodsTime/insertGoodsTime'
				} else {
					var url = 'goodsTime/updateGoodsTime'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'goodsId': this.goodsId,
						'goodsTimeId': this.goodsTimeId,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'hourPrice': this.hourPrice,
						'minutePrice': this.minutePrice,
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
								this.dialogFormVisibleTs = false
								this.timeClass()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.timeClass()
							}
						})
					}

				})
			},
			timedelete(row) {
				this.$confirm(`确定删除?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('goodsTime/deleteGoodsTimeById'),
						method: 'post',
						// data: this.$http.adornData({
						params: this.$http.adornParams({
							'goodsTimeId': row.goodsTimeId,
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
									this.timeClass()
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
			// 获取员工用户列表弹框
			userselectYg() {
				this.indexType = 2
				this.dialogFormVisibleYg = true
				this.page1 = 1
				this.phone1 = ''
				this.nickName2 = ''
				this.userClass()
			},
			// 删除员工
			ygClose(index) {
				this.employeeUserIds.splice(index, 1);
				this.userEntityList.splice(index, 1);
			},
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			// 选择用户
			userClcik() {

				for (var i in this.checkBoxData) {
					this.employeeUserIds.push(this.checkBoxData[i].userId)
					this.userEntityList.push(this.checkBoxData[i])
				}
				this.dialogFormVisibleYg = false
			},
			// 桌台直播弹框
			liveBtn(row) {
				
				if(row.goodsTips==''||row.goodsTips==null){
					this.$notify({
						message: '暂无推流链接，请先添加或者修改推流链接',
						type: 'warning',
						duration: 1500,
						onClose: () => {
						}
					})
				}else{
					this.dialogFormVisibleZb = true
					this.goodsTips = row.goodsTips
					this.playHttpFlvStream()
				}

			},
			playHttpFlvStream() {
				if (flvjs.isSupported()) {
					this.$nextTick(() => {
					      const videoElement = this.$refs.videoElement;
					      const httpFlvUrl = this.goodsTips
					      flvPlayer = flvjs.createPlayer({
					      	type: 'flv',
					      	url: httpFlvUrl, // 替换为你的直播流URL
					      	isLive: true
					      }); // 配置选项，可根据需要调整
					      console.log('1111',this.flvPlayer,'-------------', flvPlayer, )
					      flvPlayer.attachMediaElement(videoElement);
					      flvPlayer.load(); // 加载直播流
					      flvPlayer.play(); // 开始播放
					    })
					
				} else {
					this.$message({
						message: '视频加载失败',
						type: 'warning',
						duration: 1500,
						onClose: () => {}
					})
				}
			},
			clonkVideo(){
				flvPlayer.destroy();
				this.dialogFormVisibleZb = false
			}
		},
		activated() {
			let activeName = this.$route.query.activeName
			if (activeName == 'shop') {
				this.activeName = activeName
				this.shopSelect()
			}
			this.dataSelect()
		},
		beforeDestroy() {
			if (this.flvPlayer) {
				this.flvPlayer.destroy(); // 销毁播放器实例，释放资源
			}
		}

	}
</script>
<style scoped="scoped">
.merch-income-page {
	overflow-x: hidden;
}

.merch-income-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.merch-income-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.merch-income-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.merch-income-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.merch-income-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.merch-income-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.merch-income-page__filter-input {
	width: 150px;
}

.merch-income-page__filter-input--wide {
	width: 200px;
}

.merch-income-page__filter-select {
	width: 150px;
}

.merch-income-page__filter-date {
	width: 160px;
}

.merch-income-page__filter-actions {
	display: inline-flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 8px;
	margin-left: auto;
}

.merch-income-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.merch-income-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.merch-income-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.merch-income-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.merch-income-page__table-card,
.merch-income-page__detail-card {
	margin-bottom: 0;
	margin-top: 0;
}

.merch-income-page__section-title {
	margin-bottom: 12px;
	padding-left: 10px;
	font-size: 15px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
	border-left: 3px solid var(--nf-brand, #ff3530);
}

.merch-income-page__form-body {
	max-width: 800px;
}

.merch-income-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.merch-income-page__table-section {
	margin-top: 4px;
}

.merch-income-page__order-summary {
	margin-top: 12px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-brand, #ff3530);
}

.merch-income-page__kpi-row {
	margin-bottom: 12px;
}

.merch-income-page__kpi-card {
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

.merch-income-page__kpi-card--tall {
	align-items: flex-start;
}

.merch-income-page__kpi-icon {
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

.merch-income-page__kpi-icon--info {
	background: #f4f6fa;
	color: var(--nf-text-sub, #909399);
}

.merch-income-page__kpi-body {
	flex: 1;
	min-width: 0;
}

.merch-income-page__kpi-label {
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	margin-bottom: 4px;
}

.merch-income-page__kpi-sub {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	margin-bottom: 4px;
}

.merch-income-page__kpi-value {
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-brand, #ff3530);
	line-height: 1.4;
}

.merch-income-page__kpi-value span {
	margin-right: 2px;
}

.merch-income-page >>> .el-input__inner:focus,
.merch-income-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

.merch-income-page >>> .el-radio__input.is-checked .el-radio__inner {
	border-color: var(--nf-brand, #ff3530);
	background: var(--nf-brand, #ff3530);
}

.merch-income-page >>> .el-radio__input.is-checked + .el-radio__label {
	color: var(--nf-brand, #ff3530);
}

.merch-income-page >>> .el-button--primary {
	background-color: transparent;
	border-color: var(--nf-brand, #ff3530);
	color: var(--nf-brand, #ff3530);
}

.merch-income-page >>> .el-button--primary:hover,
.merch-income-page >>> .el-button--primary:focus {
	background-color: var(--nf-brand-lite, #ffe7e6);
	border-color: var(--nf-brand, #ff3530);
	color: var(--nf-brand-deep, #fc0600);
}

.merch-income-page >>> .el-button--primary.is-plain {
	background-color: transparent;
}

.menusStateTrue {
		background: #5B7BFA;
		color: white;
	}

	.menusStateTrue:hover {
		background: #5B7BFA;
		color: white;
	}

.content_item {
	margin-bottom: 16px;
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 8px;
}

.content_item > span:first-child {
	flex-shrink: 0;
	width: 120px;
	text-align: left;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
}

.content_item .margin15 {
	width: 50%;
	max-width: 400px;
}

.content_item .el-tag {
	margin-right: 8px;
	margin-bottom: 4px;
}

.avatar-uploader,
.content_item .avatar-uploader {
	width: 148px;
	height: 148px;
	background-color: #fbfdff;
	border: 1px dashed var(--nf-border, #c0ccda);
	border-radius: 6px;
	text-align: center;
	line-height: 148px;
	overflow: hidden;
}

.text_color {
	color: var(--nf-brand, #ff3530);
}

.text_color span {
	margin-right: 5px;
}

.divhove {
	position: absolute;
	width: 100%;
	height: 100%;
	left: 0;
	top: 0;
	opacity: 0;
	cursor: default;
	text-align: center;
	padding-top: 50%;
	border-radius: 6px;
	background-color: rgba(0, 0, 0, .5);
	-webkit-transition: opacity .3s;
	transition: opacity .3s;
}

.el-tag--medium {
	margin-right: 10px;
}

.divhove:hover {
	opacity: 0.8;
}

/* 规格 */
.customWidth {
		width: 60% !important;
	}

	.ruleitem {
		padding-left: 10px;
		margin-top: 15px;
	}

	.ruleitem .ruleicon {
		position: relative;
		top: 3px;
		left: 2px;
		width: 1.2em;
		height: 1.2em;
	}

	.el-tag+.el-tag {
		margin-left: 10px;
	}

	.button-new-tag {
		height: 32px;
		line-height: 31px;
		padding-top: 0;
		padding-bottom: 0;
		border-radius: 4px;
		border-top-left-radius: 0;
		border-bottom-left-radius: 0;
		background-color: #f5f7fa;
		position: relative;
		left: -5px;
		border-color: #dcdfe6;
		border: 1px solid #dcdfe6;
	}

	.input-new-tag {
		width: 90px;
		margin-left: 10px;
		vertical-align: bottom;
	}

	.el-input--small .el-input__inner {
		border-top-right-radius: 0;
		border-bottom-right-radius: 0;
	}

	/* switch按钮样式 */
	::v-deep.switchClass .el-switch__label {
		position: absolute;
		display: none;
		color: #fff !important;
	}

	/*打开时文字位置设置*/
	::v-deep.switchClass .el-switch__label--right {
		z-index: 1;
	}

	/* 调整打开时文字的显示位子 */
	::v-deep.switchClass .el-switch__label--right span {
		margin-right: 13px;
		font-size: 12px;

	}

	/*关闭时文字位置设置*/
	::v-deep.switchClass .el-switch__label--left {
		z-index: 1;
	}

	/* 调整关闭时文字的显示位子 */
	::v-deep.switchClass .el-switch__label--left span {
		margin-left: 17px;
		font-size: 12px;
	}

	/*显示文字*/
	::v-deep.switchClass .el-switch__label.is-active {
		display: block;
	}

	/* 调整按钮的宽度 */
	::v-deep.switchClass.el-switch .el-switch__core,
	.el-switch .el-switch__label {
		width: 42px !important;
		margin: 0;
	}
</style>