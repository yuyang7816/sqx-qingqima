x<template>
	<div class="locality-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">活动管理</span>
			<h1 class="locality-page__title">活动管理</h1>
			<p class="locality-page__desc">管理线下活动信息，支持按状态、名称、省份与城市筛选，维护活动进度与报名</p>
		</div>

		<div class="nf-filter-card">
			<div class="locality-page__filter-header">筛选条件</div>
			<div class="locality-page__filter-body">
				<div class="locality-page__filter-item">
					<span class="locality-page__filter-label">状态</span>
					<el-select
						class="locality-page__filter-select"
						v-model="statusT"
						placeholder="请选择状态"
						@change="phoneSelect(status)"
					>
						<el-option v-for="item in statuss" :key="item.value" :label="item.title" :value="item.id"></el-option>
					</el-select>
				</div>
				<div class="locality-page__filter-item">
					<span class="locality-page__filter-label">活动名称</span>
					<el-input
						class="locality-page__filter-input"
						@keydown.enter.native="phoneSelect"
						placeholder="请输入活动名称"
						v-model="activityNameT"
						clearable
					></el-input>
				</div>
				<div class="locality-page__filter-item">
					<span class="locality-page__filter-label">省份</span>
					<el-input
						class="locality-page__filter-input"
						@keydown.enter.native="phoneSelect"
						placeholder="请输入省份"
						v-model="provinceT"
						clearable
					></el-input>
				</div>
				<div class="locality-page__filter-item">
					<span class="locality-page__filter-label">城市</span>
					<el-input
						class="locality-page__filter-input"
						@keydown.enter.native="phoneSelect"
						placeholder="请输入城市"
						v-model="cityT"
						clearable
					></el-input>
				</div>
				<div class="locality-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="phoneSelect">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans2">重置</el-button>
					<el-button
						size="small"
						type="primary"
						icon="el-icon-plus"
						:disabled="!isAuth('locality:add')"
						@click="choiaddNotice()"
					>添加活动</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card locality-page__table-card">
		<el-table v-loading="tableDataLoading" :data="choicenData.records" stripe>
			<el-table-column prop="id" label="编号" width="80" fixed="left">
			</el-table-column>
			
			
			<el-table-column prop="name" label="活动名称" width="150">
			</el-table-column>
			<el-table-column prop="titleImg" label="封面图" width="200">
				<template slot-scope="scope">
					<div v-if="scope.row.titleImg">
						<div v-for="(item,index) in scope.row.titleImg.split(',')" :key="index"
							style="display: inline-block; margin: 3px;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
								<img style="width: 300px; height: auto" :src="item" alt="">
							</el-popover>
						</div>
					</div>
				</template>
			</el-table-column>
			<el-table-column prop="img" label="详情图" width="200">
				<template slot-scope="scope">
					<div v-if="scope.row.img">
						<div v-for="(item,index) in scope.row.img.split(',')" :key="index"
							style="display: inline-block; margin: 3px;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
								<img style="width: 300px; height: auto" :src="item" alt="">
							</el-popover>
						</div>
					</div>
				</template>
			</el-table-column>
			<el-table-column prop="details" label="活动详情" width="250">
				<template slot-scope="scope">
					<el-popover placement="top-start" title="" trigger="hover">
						<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
							slot="reference">{{scope.row.details}}</div>
						<div style="width: 500px;" class="_divs" v-html="scope.row.details"></div>
					</el-popover>
				</template>
			</el-table-column>
			<el-table-column prop="scShop.shopAddress" label="地址" width="150">
				<template slot-scope="scope">
					<div >
						{{scope.row.province}}{{scope.row.city}}{{scope.row.district}}{{scope.row.address}}
					</div>
					<div>经度：{{scope.row.longitude ? scope.row.longitude : '未绑定'}}</div>
					<div>纬度：{{scope.row.latitude ? scope.row.latitude : '未绑定'}}</div>
				</template>
			</el-table-column>
			<el-table-column prop="startTime" label="活动开始时间" width="100">
			</el-table-column>
			<el-table-column prop="endTime" label="活动结束时间" width="100">
			</el-table-column>
			<!-- <el-table-column prop="peopleNum" label="报名人数">
			</el-table-column> -->
			<!-- <el-table-column prop="contactNum" label="联系次数" width="160">
			</el-table-column> -->
			<el-table-column prop="pageView" label="浏览量" width="160">
			</el-table-column>
			<!-- <el-table-column prop="content" label="审核理由" width="160">
				<template slot-scope="scope">
					<el-popover placement="top-start" title="" trigger="hover">
						<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
							slot="reference">{{scope.row.content}}</div>
						<div style="width: 300px;">{{scope.row.content}}</div>
					</el-popover>
				</template>
			</el-table-column> -->
			<el-table-column prop="activeState" label="活动进度" fixed='right'>
				<template slot-scope="scope">
					<div v-if="scope.row.activeState==-1">不可报名</div>
					<div v-if="scope.row.activeState==0">待开始</div>
					<div v-if="scope.row.activeState==1">报名中</div>
					<div v-if="scope.row.activeState==2">进行中</div>
					<div v-if="scope.row.activeState==3">已结束</div>
					<el-button size="mini" type="primary" style="margin: 3px;" @click="jindu(scope.row)" >修改
					</el-button>
				</template>
			</el-table-column>
			<el-table-column prop="status" label="状态" width="100" fixed='right'>
				<template slot-scope="scope">
					<span style="color: #13ce66;" v-if="scope.row.status === 1 ">上架</span>
					<span style="color: #ff4949;" v-if="scope.row.status === 2 ">下架</span>
					<el-switch v-model="scope.row.status" @change="change(scope.row)"
						:active-value="1" :inactive-value="2" active-color="#13ce66"
						inactive-color="#ff4949">
					</el-switch>
				</template>
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="160">
			</el-table-column>
			<el-table-column label="操作" prop="id" width="200" fixed='right'>
				<template slot-scope="scope">
					<el-button size="mini" type="primary" style="margin: 3px;" plain
						@click="shenhe( scope.row)">报名列表</el-button>
					<el-button size="mini" type="primary" style="margin: 3px;" @click="choiCompile(scope.row)"
						v-if="scope.row.status != 3 ">修改
					</el-button>
					<!-- <el-button size="mini" type="warning" style="margin: 3px;" plain
						@click="qiandao( scope.row)">签到列表</el-button> -->
					<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')" style="margin: 3px;"
						@click="choidelete(scope.row)">删除
					</el-button>
					<!-- <el-button size="mini" type="primary" v-if="scope.row.status === 6 "
						:disabled="!isAuth('locality:update')" style="margin: 3px;" @click="jieshuBtn(scope.row)">开始活动
					</el-button>
					<el-button size="mini" type="info"
						v-if="scope.row.status === 1||scope.row.status === 6||scope.row.status === 7||scope.row.status === 8 "
						:disabled="!isAuth('locality:update')" style="margin: 3px;" @click="quxiaoBtn(scope.row)">取消活动
					</el-button> -->
					<!-- <el-button size="mini" type="primary" v-if="scope.row.status === 1 "
						:disabled="!isAuth('locality:update')" style="margin: 3px;" @click="tingzhi(scope.row)">停止报名
					</el-button> -->
					<el-button size="mini" type="warning" v-if="scope.row.status === 1 "
						:disabled="scope.row.activeState==3" style="margin: 3px;" @click="jieshu(scope.row)">结束活动
					</el-button>
					<!-- <el-button size="mini" type="danger" v-if="scope.row.status === 0 "
						:disabled="!isAuth('locality:shenhe')" style="margin: 3px;" @click="shenhedelete(scope.row)">审核
					</el-button> -->
				</template>
			</el-table-column>
		</el-table>
		<div class="locality-page__pagination">
			<el-pagination
				@size-change="handleSizeChange1"
				@current-change="handleCurrentChange1"
				:page-sizes="[5, 10, 20, 30, 50, 100]"
				:page-size="size"
				:current-page="page"
				layout="total,sizes, prev, pager, next,jumper"
				:total="choicenData.total"
			></el-pagination>
		</div>
		</div>

		<!-- 添加、修改活动 弹框 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible5" center>
			
			<!-- 
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">商家：</span>
				<el-input v-model="shopName" @focus="shopselect" style="width:50%;" placeholder="请选择商家">
				</el-input>
			</div> -->
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">发布人：</span>
				<el-input v-model="nickName1" @focus="userselect" style="width:50%;" placeholder="请选择发布人">
				</el-input>
			</div> -->
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动名称：</span>
				<el-input v-model="name" style="width:50%;" placeholder="请输入活动名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动开始时间：</span>
				<el-date-picker style="width: 50%;" v-model="startTime" align="right" type="datetime"
					format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择活动开始时间">
				</el-date-picker>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动截止时间：</span>
				<span class="block">
					<el-date-picker style="width: 50%;" v-model="endTime" align="right" type="datetime"
						format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择活动截止时间">
					</el-date-picker>
				</span>
			</div>
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 200px;display: inline-block;text-align: right;">封面图：</span>
				<div style="display: flex;flex-wrap: wrap;">
					<div class="imgs" v-for="(item,index) in titleImg" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="dels(index)"></i>
						</span>
					</div>
					<div class="imgs">
						<el-upload :action="$http.adornUrlUp('alioss/upload')"
							style="border: 1px dashed #c0ccda;text-align: center;line-height: 148px; "
							:show-file-list="false" :on-success="handleRemove" v-if="titleImg.length<1">
							<i class="el-icon-plus"></i>
						</el-upload>
						<el-dialog :visible.sync="dialogVisible">
							<img width="100%" :src="dialogImageUrl" alt="">
						</el-dialog>
					</div>
				</div>
			</div>
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 200px;display: inline-block;text-align: right;">详情图：</span>
				<div style="display: flex;flex-wrap: wrap;">
					<div class="imgs" v-for="(item,index) in img" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="dels2(index)"></i>
						</span>
					</div>
					<div class="imgs">
						<el-upload :action="$http.adornUrlUp('alioss/upload')"
							style="border: 1px dashed #c0ccda;text-align: center;line-height: 148px; "
							:show-file-list="false" :on-success="handleRemove2" v-if="img.length<5">
							<i class="el-icon-plus"></i>
						</el-upload>
						<el-dialog :visible.sync="dialogVisible">
							<img width="100%" :src="dialogImageUrl" alt="">
						</el-dialog>
					</div>
				</div>
			</div>
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">报名人数：</span>
				<el-input v-model="peopleNum" type="number" style="width:50%;"
					placeholder="请输入报名人数"></el-input>
			</div> -->
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">浏览量：</span>
				<el-input v-model="pageView" type="number" style="width:50%;"
					placeholder="请输入浏览量"></el-input>
			</div>
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">联系次数：</span>
				<el-input v-model="contactNum" type="number" style="width:50%;"
					placeholder="请输入联系次数"></el-input>
			</div> -->
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">报名状态：</span>
				<el-radio-group v-model="activeState">
					<el-radio :label="-1">不可报名</el-radio>
					<el-radio :label="0">待开始</el-radio>
					<el-radio :label="1">报名中</el-radio>
					<el-radio :label="2">进行中</el-radio>
					<el-radio :label="3">已结束</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动详情：</span>
				<!-- <el-input v-model="details" style="width:50%;" placeholder="请输入活动详情" type="textarea"
					:rows="3"></el-input> -->
				<quill-editor ref="myTextEditor" v-model="details" :options="quillOption"
					style="padding-bottom: 50px;height: 500px;width: 50%;display: inline-table;margin-bottom: 60px;">
				</quill-editor>
			</div>
			<div class="content_item" style="margin-bottom: 10px;">
				<span span style="display: inline-block;text-align: right;width: 200px;">城市：</span>
				<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddr"
					v-model="storeAddress" :placeholder="storeAddre" @change="handleChange55"
					:value="storeAddre">
				</el-cascader>
			</div>
			<div class="content_item" style="margin-bottom: 10px;">
				<span style="display: inline-block;text-align: right;width: 200px;">详细地址:</span>
				<el-input style="width:50%;" class="margin15" placeholder="请输入详细地址" v-model="address"
					autosize @keydown.enter.native="select"></el-input>
				<el-button type="info" plain @click="select()">获取经纬度</el-button>
			</div>
			<div class="content_item" style="margin-bottom: 10px;">
				<span style="display: inline-block;text-align: right;width: 200px;">台球馆经度:</span>
				<el-input style="width:50%;" class="margin15" disabled placeholder="请输入台球馆经度"
					v-model="longitude" autosize></el-input>
			</div>
			<div class="content_item" style="margin-bottom: 10px;">
				<span style="display: inline-block;text-align: right;width: 200px;">台球馆纬度:</span>
				<el-input style="width:50%;" class="margin15" disabled placeholder="请输入台球馆纬度"
					v-model="latitude" autosize></el-input>
			</div>
			<div>
				<div id="container1" style="width:80%;height:500px;margin-left: 10%;"></div>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible5=false">取 消</el-button>
				<el-button type="primary" @click="addmissionNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		
		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center width="70%">
			<div style="margin:5px;display: inline-block;">
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
					v-model="phone1"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
					v-model="nickName2"></el-input>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclose">
					重置
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.list">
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
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="120">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="confirm(scope.row)">确定
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.totalCount">
				</el-pagination>
			</div>
		</el-dialog>

		<!-- 报名列表 -->
		<el-dialog title="报名列表" :visible.sync="dialogFormVisible8" center width="80%">
			<el-button style='margin-left:15px;' size="mini" type="warning" icon="document"
				@click="exportBtn">导出Excel
			</el-button>
			<el-table width="780px" v-loading="tableDataLoadingB" :data="baomingData.list">
				<el-table-column fixed prop="id" label="编号" width="50">
				</el-table-column>
				<el-table-column prop="userName" label="报名用户" width="120" fixed="left">
					<template slot-scope="scope">
						<span style="color: #ff3530;cursor: pointer;"
							@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像">
				  <template slot-scope="scope">
				    　　<img :src="scope.row.avatar" width="60" height="60" />
				  </template>
				</el-table-column>
				<el-table-column prop="phone" label="用户手机号">
				</el-table-column>
				<el-table-column prop="name" label="活动名称">
				</el-table-column>
				<el-table-column prop="titleImg" label="封面图" width="100">
					<template slot-scope="scope">
						<div v-if="scope.row.titleImg">
							<div v-for="(item,index) in scope.row.titleImg.split(',')" :key="index"
								style="display: inline-block; margin: 3px;">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
									<img style="width: 300px; height: auto" :src="item" alt="">
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="startTime" label="活动开始时间" width="160">
				</el-table-column>
				<el-table-column prop="endTime" label="活动结束时间" width="160">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column prop="status" label="报名状态" fixed='right'>
					<template slot-scope="scope">
						<div v-if="scope.row.status==1">报名中</div>
						<div v-if="scope.row.status==2">取消报名</div>
						<div v-if="scope.row.status==3">活动结束</div>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="180"  fixed='right'>
				  <template slot-scope="scope">
				    <el-button size="mini" type="warning" @click="quxiao(scope.row)" v-if="scope.row.status==1">取消
				    </el-button>
						  <el-button size="mini" type="danger" @click="deletes(scope.row)">删除
						  </el-button>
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

		<!-- 活动相册  -->
		<el-dialog title="活动相册" :visible.sync="dialogFormVisibleXc" center width="80%">
			<el-table v-loading="tableDataLoadingB" :data="baomingData.list">
				<el-table-column prop="activityPhotoId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="上传用户" width="120">
					<template slot-scope="scope">
						　<span v-if="scope.row.userName" style="color: #ff3530;cursor: pointer;"
							@click="updatesvideo(scope.row.userId)">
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
				<el-table-column prop="photo" label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')" style="margin: 3px;"
							@click="choideleteDe(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeXc" @current-change="handleCurrentChangeXc"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
					layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 商家列表  -->
		<el-dialog title="商家列表" :visible.sync="dialogFormVisibleBh" center width="80%">
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>店铺名称:</span>
				<el-input style="width: 200px;" @keydown.enter.native="buhuoBtns" placeholder="请输入店铺名称"
					v-model="shopNameB">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>手机号:</span>
				<el-input style="width: 200px;" @keydown.enter.native="buhuoBtns" placeholder="请输入手机号" v-model="phoneB">
				</el-input>&nbsp;&nbsp;
			</div>
			<el-button size="mini" type="primary" style="margin: 3px;" @click="buhuoBtns()">查询
			</el-button>
			<el-table v-loading="tableDataLoadingB" :data="baomingData.list">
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
				<el-table-column prop="nickname" label="用户昵称" width="120">
					<template slot-scope="scope">
						<span style="color: #ff3530;cursor: pointer;"
							@click="updatesvideo(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="store_address" label="台球馆地址" width="200">
					<template slot-scope="scope">
						<div>
							{{scope.row.tearoomProvince}}{{scope.row.tearoomCity}}{{scope.row.tearoomDistrict}}{{scope.row.tearoomAddress}}
						</div>
						<div>经度：{{scope.row.tearoomLongitude ? scope.row.tearoomLongitude : '未绑定'}}</div>
						<div>纬度：{{scope.row.tearoomLatitude ? scope.row.tearoomLatitude : '未绑定'}}</div>
					</template>
				</el-table-column>
				<el-table-column prop="startTime" label="营业时间" width="100">
					<template slot-scope="scope">
						<div>{{scope.row.startTime}}--{{scope.row.endTime}}</div>
					</template>
				</el-table-column>
				<el-table-column prop="sales" label="销量">
					<template slot-scope="scope">
						<span>{{scope.row.sales ? scope.row.sales : '0'}}</span>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="xzShop(scope.row)"
							style="margin: 3px;">选择</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeBh" @current-change="handleCurrentChangeBh"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
					layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 结束时间  -->
		<el-dialog title="结束时间" :visible.sync="dialogFormVisibleJssj" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">结束时间：</span>
				<span class="block">
					<el-date-picker style="width: 50%;" v-model="activityEndTime" align="right" type="datetime"
						format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择结束时间">
					</el-date-picker>
				</span>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisibleJssj=false">取 消</el-button>
				<el-button type="primary" @click="kaishi()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 审核  -->
		<el-dialog title="审核" :visible.sync="dialogFormVisibleSh" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
				<el-radio-group v-model="statusSh">
					<el-radio :label="1">通过</el-radio>
					<el-radio :label="2">拒绝</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核理由：</span>
				<el-input v-model="auditContent" style="width:50%;" placeholder="请输入审核理由" type="textarea"
					:rows="3"></el-input>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisibleSh=false">取 消</el-button>
				<el-button type="primary" @click="shenheBtn()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 活动进度弹框 -->
		<el-dialog title="活动进度" :visible.sync="dialogFormVisible12" center>
			<el-radio-group v-model="jindus" style="width: 100%;margin-bottom: 30px;margin-left: 100px;">
		    <el-radio :label="-1">不可报名</el-radio>
		    <el-radio :label="0">待开始</el-radio>
				<el-radio :label="1">报名中</el-radio>
				<el-radio :label="2">进行中</el-radio>
		    <el-radio :label="3">已结束</el-radio>
			</el-radio-group>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible12 = false">取 消</el-button>
				<el-button type="primary" @click="huodongjindu()">确 定</el-button>
			</div>
		</el-dialog>
		
	</div>
</template>

<script>
	import {
		quillEditor
	} from 'vue-quill-editor'
	import 'quill/dist/quill.core.css'
	import 'quill/dist/quill.snow.css'
	import 'quill/dist/quill.bubble.css'
	import quillConfig from '../selfShop/quill-config.js'
	import axios from 'axios';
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
	var cityOptions = []
	var geocoder, map, markersArray = [];
	export default {
		components: {
			quillEditor
		},
		data() {
			return {
				dialogWidth: 0,
				size: 10,
				page: 1,
				size1: 10,
				page1: 1,
				size2: 10,
				page2: 1,
				state: '',
				limit: 10,
				classifys: 6,
				openValue: 0,
				closeValue: 2,
				openValue1: '0',
				closeValue1: '1',
				openValue2: 0,
				closeValue2: 1,
				openValue3: 1,
				closeValue3: 2,
				title: '',
				type: '',
				name: '',
				keyword: '',
				describes: '',
				checkBoxData: [], //多选框选择的值
				method: 'false',
				formLabelWidth: '200px',
				activeName: 'third',
				tableDataLoading: true,
				tableDataLoading2: false,
				tableDataLoading4: false,
				tableDataLoadingB: false,
				dialogFormVisible3: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible5: false,
				dialogFormVisible6: false,
				dialogFormVisible7: false,
				dialogFormVisible8: false,
				dialogFormVisible9: false,
				dialogFormVisible10: false,
				dialogImageUrl: [],
				homeData: [],
				homeData1: [{
					id: 0,
					name: '全部'
				}],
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
				choicenData: {},
				pinglunData: {},
				renwuId: '',
				url: '',
				imageUrl: '',
				id: '',
				userId: '',
				userNameT: '',
				activityNameT: '',
				shopNameT: '',
				cityT: '',
				phoneT: '',
				classifyIds: '',
				statusT: '',
				statuss: [{ // 0待审核  1上架  2下架 3驳回
						id: '',
						title: '全部'
					},
					// {
					// 	id: 0,
					// 	title: '待审核'
					// },
					{
						id: 1,
						title: '上架'
					},
					{
						id: 2,
						title: '下架'
					},
					// {
					// 	id: 3,
					// 	title: '驳回'
					// },
					
					
				],
				activityTypeT: '',
				gameIdT: '',
				provinceT:'',
				
				// 发布信息
				activityName: '', //活动名称
				activityMan: '', //男生人数
				userIdss: '', //用户id
				activityGirl: '', //女生人数
				cat: '', //猫数量
				mouse: '', //鼠数量
				giftMouseNum: '', //礼物鼠
				snacksMouseNum: '', //零食鼠
				lifeMouseNum: '', //生命鼠
				infectMouseNum: '', //感染鼠
				kissMouseNum: '', //亲亲鼠
				convertMouseNum: '', //转换鼠
				beautyMouseNum: '', //美人鼠
				talentMouseNum: '', //才艺鼠
				flyMouseNum: '', //飞飞鼠
				pkMouseNum: '', //pk鼠
				randomNum: '', //随机身份

				roleMinute: '', //随机身份转变时间
				isSex: 2,
				activityImg: [], //主图
				activityDetailsImg: [], //活动展示图
				percentage: 0, //进度条
				percentage2: 0, //进度条
				voiceIntroduce: '', //语音介绍
				gameId: '', //游戏id
				areaId: '', //活动区域Id
				dizhiType: 1,
				areaData: [],
				activityType: 2, //活动分类
				activityPhone: '', //联系人电话
				price: '', //男生支付金额
				girlPrice:'',//女生支付金额
				activityAddress: '', //详细地址
				latitude: '', //纬度
				longitude: '', //经度
				city: '', //市
				orderTakingTime: '',
				status: '', //状态0待审核  1上架  2下架 3驳回 (修改添加不传)
				phone: '', //电话
				phone1: '',
				pickeroptions: {
					selectableRange: '00:00:01 - 23:59:59'
				},
				activityDate: '',
				activityEndDate: '',

				options: regionData,
				storeAddress: [],
				storeAddre: '请选择城市',
				province: '', //省
				district: '', //区
				ids: '', //信息id
				nickName: '',
				nickName1: '',
				nickName2: '',
				userIds: {}, //用户列表
				bq: '', //输入的标签名
				missions: 0,
				shenheId: 0, //审核id
				contents: '', //驳回理由
				dialogVisible: false,
				radio: 0,
				multipleSelection: [],
				campus: '',
				campus1: '',
				campusName: '',
				homeData2: [],
				quillOption: quillConfig,
				statusIdd: 1,
				tableData: {},
				renwuTitles: '添加活动',
				gameName: '',
				activityContent: '', //活动规则
				activityDetails: '', //活动须知
				address: '',
				maxDistance: '',
				dialogFormVisibleBq: false,
				pageB: 1,
				limitB: 50,
				biaoqianData: {},
				dialogFormVisibleBqadd: false,
				image: '',
				formBq: 1,
				isWangZhe: [],
				gameType: 1,
				activityId: '',
				pageB: 1,
				limitB: 10,
				baomingData: {},
				dialogFormVisibleQd: false,
				dialogFormVisibleXc: false,
				dialogFormVisibleZq: false,
				dialogFormVisibleJssj: false,
				activityEndTime: '',
				dialogFormVisibleBh: false,
				dialogFormVisibleSh: false,
				auditContent: '',
				statusSh: '',
				dialogFormVisible: false,
				userData: {},
				content: '',
				isFabuGame: 1,
				isBaomingfei: 1,
				phoneB: '',
				shopNameB: '',
				shopId: '',
				shopName: '',
				
				
				id: 1, //信息id
				name: "", //名称
				details: "", //详情
				titleImg: [], //封面图
				img: [], //详情图
				status: 1, //状态  0待审核  1上架  2下架 3驳回
				pageView: 1, //浏览量
				contactNum: 1, //联系次数
				content: "", //审核内容
				activeState: 1, //报名状态 -1不可报名 0待开始 1报名中 2进行中  3已结束
				peopleNum: 1, //报名人数
				startTime: "", //活动的开始时间
				endTime: "", //活动的截止时间
				province: '', //省
				city: '', //市
				district: '', //区
				address: '', //详细地址
				latitude: '', //纬度
				longitude: '', //经度
				options: regionData,
				storeAddress: [],
				storeAddre: '请选择城市',

				// 新建地址
				dialogFormVisibleDz: false,
				addressName: '',
				isEnable: '',
				remarks: '',
				
				flag: '',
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
				info1: {
					stockDate1: this.getNowTime1(), //日期
				},
				times: '',
				totalMoney: 0,
				totalBaoming: 0,
				totalQiandao: 0,
				shopName: '',
				paymentType:1,
				priceType:2,
				tableDataVip:[],
				vipIndex:'',
				dialogFormVisible12:false,
				jindus:-2,
				shenheId:''
			}
		},
		methods: {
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
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 日期选择3
			animeDat3(value) {
				let vanumber = value
				var datas = this.info1.stockDate1
				if (vanumber === 1) {
					this.flag = 1
					this.times = datas
					this.InformationSelect()
				}
				if (vanumber === 2) {

					this.flag = 2
					this.times = datas.slice(0, 7)
					this.InformationSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.times = datas.slice(0, 4)
					this.InformationSelect()

				}
			},
			animeSelect3() {
				var datas = this.info1.stockDate1
				console.log('时间：', this.info1.stockDate1)
				if (this.flag == 1) {
					console.log(datas)
					this.times = datas
					this.InformationSelect()
				}
				if (this.flag == 2) {
					console.log(datas.slice(0, 7))
					this.times = datas.slice(0, 7)
					this.InformationSelect()
				}
				if (this.flag == 3) {
					console.log(datas.slice(0, 4))
					this.times = datas.slice(0, 4)
					this.InformationSelect()

				}

			},
			handleSizeChange1(val) {
				this.size = val
				this.InformationSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.InformationSelect()
			},
			handleSizeChange2(val) {
				this.size1 = val
				this.tableDataLoading4 = true
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.page1 = val
				this.tableDataLoading4 = true
				this.userClass()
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
			handleSizeChangeBh(val) {
				this.limitB = val
				this.buhuoSelect()
			},
			handleCurrentChangeBh(val) {
				this.pageB = val
				this.buhuoSelect()
			},
			handleSizeChangeLtnr(val) {
				this.limitB = val;
				this.neirongSelect(this.activityId)
			},
			handleCurrentChangeLtnr(val) {
				this.pageB = val;
				this.neirongSelect(this.activityId)
			},
			handleClick(tab, event) {
				this.campus = ''
				this.campus1 = ''
				this.page = 1
				if (tab._props.label == '活动列表') {
					this.type = 2
					this.InformationSelect()
				}

			},

			//添加活动
			choiaddNotice() {
				this.renwuTitles = '添加活动'
				this.dialogFormVisible5 = true
				
				this.id = ''
				this.name = ''
				this.details = ''
				this.titleImg = []
				this.img = []
				this.status = 1
				this.pageView = ''
				this.contactNum = ''
				this.activeState = 0
				this.startTime = ''
				this.endTime = ''
				this.province = '' //省
				this.city = ''
				this.district = '' //区
				this.address = ''
				this.longitude = ''
				this.latitude = ''
				this.storeAddress = []
				this.storeAddre = '请选择城市'
				this.ids = ''
				// this.areaSelect()
				this.getMyLocation()
			},
			// 查询
			phoneSelect() {
				this.page = 1
				this.InformationSelect()
			},
			phoneSelectT() {
				this.page = 1
				this.gameIdT = ''
				this.provinceT = ''
				this.InformationSelect()
			},
			// 重置
			cleans2() {
				this.statusT = ''
				this.activityNameT = ''
				this.cityT = ''
				this.phoneT = ''
				this.userNameT = ''
				this.classifyIds = ''
				this.activityTypeT = ''
				this.gameIdT = ''
				this.flag = ''
				this.times = ''
				this.shopNameT = ''
				this.info1.stockDate1 = this.getNowTime1()
				this.page = 1
				this.InformationSelect()
				this.xianshi()
			},
			// 获取活动类型启用列表
			homeSelectT() {

				this.$http({
					url: this.$http.adornUrl(`game/queryGame`),
					method: 'get',
					params: this.$http.adornParams({
						'activityType': this.activityTypeT
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.homeData1 = data.data
					// if (data.data) {
					// 	for (var i in data.data) {
					// 		this.homeData1.push(data.data[i])
					// 		data.data[i].state = Number(data.data[i].state)
					// 	}
					// }
					// this.homeData = data.data
				})


			},
			homeSelect() {
				this.$http({
					url: this.$http.adornUrl(`game/queryGame`),
					method: 'get',
					params: this.$http.adornParams({
						'activityType': this.activityType
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					// this.homeData1 = [{
					// 	id: '',
					// 	gameName: '全部'
					// }]
					// if (data.data) {
					// 	for (var i in data.data) {
					// 		this.homeData1.push(data.data[i])
					// 		data.data[i].state = Number(data.data[i].state)
					// 	}
					// }
					this.homeData = data.data
				})

			},
			activityTypeBtn() {
				this.gameId = ''
				this.homeSelect()
			},
			// 获取活动区域
			areaSelect() {

				this.$http({
					url: this.$http.adornUrl('admin/banArea/getBanAreaList'),
					method: 'get',
					params: this.$http.adornParams({
						'remarks': ''
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.areaData = data.data.records
				})
			},
			// 信息数据
			InformationSelect() {
				this.tableDataLoading = true
				this.totalMoney = 0
				this.totalBaoming = 0
				this.totalQiandao = 0
				this.userId = this.$store.state.user.id
				this.$http({
					url: this.$http.adornUrl('information/selectInformationList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userName': this.userNameT,
						'phone': this.phoneT,
						'status': this.statusT,
						'search': this.activityNameT,
						'province': this.provinceT,
						'city': this.cityT,
						'district': '',
						// 'shopName': this.shopNameT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					// for (var i in data.data.list) {
					// 	if (data.data.list[i].price) {
					// 		this.totalMoney = this.totalMoney + Number(data.data.list[i].price)
					// 	}
					// 	if (data.data.list[i].girlPrice) {
					// 		this.totalMoney = this.totalMoney + Number(data.data.list[i].girlPrice)
					// 	}
					// 	if (data.data.list[i].counts) {
					// 		this.totalBaoming = this.totalBaoming + Number(data.data.list[i].counts)
					// 	}
					// 	if (data.data.list[i].signCounts) {
					// 		this.totalQiandao = this.totalQiandao + Number(data.data.list[i].signCounts)
					// 	}
					// }
					let returnData = data.data
					this.choicenData = returnData
				})
			},
			// 封面图片上传
			handleAvatarSuccess5(file) {
				this.titleImg = file.data;
			},
			onprogress(event, file, fileList) {
				console.log('event, file, fileList', parseInt(event.percent))
				this.percentage = parseInt(event.percent)
			},

			onprogress2(event, file, fileList) {
				console.log('event, file, fileList', parseInt(event.percent))
				this.percentage2 = parseInt(event.percent)
			},
			// 详情图片上传
			handleRemove(file, ) {
				this.titleImg.push(file.data);
			},
			// 删除详情图
			dels(index) {
				console.log(this.titleImg)
				this.titleImg.splice(index, 1);

			},
			// 详情图片上传
			handleRemove2(file, ) {
				this.img.push(file.data);
			},
			// 删除详情图
			dels2(index) {
				console.log(this.img)
				this.img.splice(index, 1);

			},

			// 获取省市区
			handleChange55(value) {
				value = this.$refs['cascaderAddr'].currentLabels
				this.province = value[0]
				this.city = value[1]
				this.district = value[2]
				if (this.city == '市辖区') {
					this.city = this.province
				}

				console.log(this.$refs['cascaderAddr'].currentLabels)
			},
			//定位获得当前位置信息
			getMyLocation() {

				var geolocation = new qq.maps.Geolocation("PHPBZ-TTJCD-7V34L-HTOWA-U5Q2E-ARBT2", "省钱兄活动报名");

				geolocation.getIpLocation(this.showPosition, this.showErr);
				// geolocation.getLocation(this.showPosition, this.showErr);//或者用getLocation精确度比较高
			},
			showPosition(position) {
				console.log(position);
				// this.latitude = position.lat;
				// this.longitude = position.lng;
				// this.city = position.city;
				this.setMap();
			},
			showErr(e) {
				console.log("定位失败", e);
				this.getMyLocation(); //定位失败再请求定位，测试使用
			},
			//位置信息在地图上展示
			setMap() {
				//步骤：定义map变量 调用 qq.maps.Map() 构造函数   获取地图显示容器
				//设置地图中心点
				var myLatlng = new qq.maps.LatLng(this.latitude, this.longitude);
				//定义工厂模式函数
				var myOptions = {
					zoom: 13, //设置地图缩放级别
					center: myLatlng, //设置中心点样式
					mapTypeId: qq.maps.MapTypeId.ROADMAP //设置地图样式详情参见MapType
				}
				// //获取dom元素添加地图信息
				var map = new qq.maps.Map(document.getElementById("container1"), myOptions);
				//给地图添加点击事件

				//给定位的位置添加图片标注
				var marker = new qq.maps.Marker({
					position: myLatlng,
					map: map
				});
				// `````````````
				var that = this;
				if (that.longitude == '') {
					var center = new qq.maps.LatLng(34.34281541842994, 108.93970884382725);
				} else {
					var center = new qq.maps.LatLng(that.latitude, that.longitude);
				}

				var map = new qq.maps.Map(document.getElementById("container1"), {
					center: center,
					zoom: 13
				});
				var marker = new qq.maps.Marker({
					position: center,
					map: map
				});
				var latlngBounds = new qq.maps.LatLngBounds();
				qq.maps.event.addListener(map, "click", function(event) {
					console.log(event, qq.maps);
					that.longitude = event.latLng.getLng(); // 经度
					that.latitude = event.latLng.getLat(); // 纬度

					jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event
						.latLng.getLng() + '&key=PHPBZ-TTJCD-7V34L-HTOWA-U5Q2E-ARBT2&get_poi=1&output=jsonp', {
							myCustomUrlParam: 'veryNice'
						}).then(response => {
						console.log('response', response, response.result.address_component.city)
						that.address = response.result.formatted_addresses.recommend
						that.city = response.result.address_component.city
					}).catch(error => {
						// handle error
					}).then(() => {
						// always executed
					});
					if (markersArray) {
						for (let i in markersArray) {
							markersArray[i].setMap(null);
						}
					}
					if (!marker) {
						marker = new qq.maps.Marker({
							map: map,
							position: event.latLng
						});
					} else {
						marker.setPosition(event.latLng)
					}

					// markersArray.push(marker);

				});
				geocoder = new qq.maps.Geocoder({
					complete: function(result) {
						console.log(result);
						that.longitude = result.detail.location.lng;
						that.latitude = result.detail.location.lat;
						map.setCenter(result.detail.location);
						var marker = new qq.maps.Marker({
							map: map,
							position: result.detail.location
						});
						markersArray.push(marker);
					}
				});
				console.log('-----------------', that.city, )
			},
			// 地图定位
			select() {
				console.log(this.city, )

				// if (this.city == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请在地图上定位获取经纬度',
				// 		type: 'warning'
				// 	});
				// 	return
				// } else {
				var add = this.province + this.city + this.district + this.address
				let that = this
				jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + add +
					'&key=PHPBZ-TTJCD-7V34L-HTOWA-U5Q2E-ARBT2&get_poi=1&output=jsonp', {
						myCustomUrlParam: 'veryNice'
					}).then(response => {
					// handle success
					if (response.message == '查询无结果') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '详细地址输入有误，请重新输入',
							type: 'warning'
						});
						return
					}
					console.log('response', response)
					that.longitude = response.result.location.lng; // 经度
					that.latitude = response.result.location.lat; // 纬度
					that.city = response.result.address_components.city;
					// that.address = response.result.address_components.province + response.result.address_components
					// 	.city + response.result.address_components.district + response.result.title
					that.setMap()
				}).catch(error => {
					// handle error
				}).then(() => {
					// always executed
				});
				// }

			},
			// 获取用户列表弹框
			userselect() {
				this.dialogFormVisible3 = true
				this.tableDataLoading4 = true
				this.userClass()
			},
			// 获取用户列表
			userClass() {
				this.$http({
					// url: this.$http.adornUrl('userCertification/queryUserCertification'),
					// method: 'get',
					// params: this.$http.adornParams({
					// 	'page': this.page1,
					// 	'limit': this.size1,
					// 	'name': this.nickName2,
					// 	'phone': this.phone1
					// })

					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'member': -1,
						'userName': this.nickName2,
						'inviterCode': '',
						'startTime': '',
						'endTime': '',
						'isAuthentication': -1,
						'phone': this.phone1,
						'isActivity': 1,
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
				this.page = 1
				this.tableDataLoading4 = true
				this.userClass()
			},
			// 重置用户列表数据
			userclose() {
				this.phone1 = ''
				this.nickName2 = ''
				this.tableDataLoading4 = true

				this.userClass()
			},
			// 确定用户
			confirm(row) {
				this.userIdss = row.userId
				this.nickName1 = row.userName
				this.phone = row.phone
				// if (this.nickName == '' || this.nickName == null) {
				// 	this.nickName = row.phone
				// }
				this.dialogFormVisible3 = false
			},
			// 确定添加
			addmissionNoticeTo() {
				
				if (this.name == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入活动名称',
						type: 'warning'
					});
					return
				}
				if (this.name.length > 20) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '活动名称长度不得高于20个字',
						type: 'warning'
					});
					return
				}
				
				if (this.startTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择活动开始时间',
						type: 'warning'
					});
					return
				}
				if (this.endTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择活动截止时间',
						type: 'warning'
					});
					return
				}
				let date1 = new Date(this.startTime);
				let date2 = new Date(this.endTime);
				// if (date1.getTime() < date2.getTime()) {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '活动时间必须大于报名截止时间',
				// 		type: 'warning'
				// 	});
				// 	return
				// }

				if (this.titleImg.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传封面图',
						type: 'warning'
					});
					return
				}
				if (this.img.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传活动详情图',
						type: 'warning'
					});
					return
				}
				
				
				let urls = ''
				if (this.renwuTitles == '添加活动') {
					urls = 'information/insertInformation'
				} else {
					urls = 'information/updateInformation'
				}

				let that = this
				setTimeout(function() {
					that.$http({
						url: that.$http.adornUrl(urls),
						method: 'post',
						data: that.$http.adornData({
							// params: that.$http.adornParams({
							'id': that.id,
							'name': that.name,
							'details': that.details,
							'titleImg': that.titleImg.toString(),
							'img': that.img.toString(),
							'status': that.status,
							'pageView': that.pageView,
							'contactNum': that.contactNum,
							'activeState': that.activeState,
							'startTime': that.startTime,
							'endTime': that.endTime,
							'province': that.province,
							'city': that.city,
							'district': that.district,
							'address': that.address,
							'longitude': that.longitude,
							'latitude': that.latitude,	
							
						})
					}).then(({
						data
					}) => {
						console.log('提交结果', data)
						if (data.code == 0) {
							that.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									that.dialogFormVisible5 = false
									that.InformationSelect()
								}
							})
						} else {
							that.$message({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'warning'
							});
						}
					})
				}, 1000)
			},

			// 报名列表弹框
			shenhe(row) {
				this.activityId = row.id
				this.pageB = 1
				this.dialogFormVisible8 = true
				this.baomingSelect()
			},
			// 获取报名列表
			baomingSelect() {
				this.tableDataLoadingB = true
				this.$http({
					url: this.$http.adornUrl('sign/selectSignList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'informationId': this.activityId,
						'nickName': '',
						'integralStatus': '',
						'status': '',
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
			quxiao(row){
					  let delid = row.id
					  this.$confirm(`确定取消报名?`, '提示', {
					    confirmButtonText: '确定',
					    cancelButtonText: '取消',
					    type: 'warning'
					  }).then(() => {
					    this.$http({
					      url: this.$http.adornUrl(`sign/updateSignStatus?id=${delid}`),
					      method: 'post',
					      params: this.$http.adornParams({})
					    }).then(({
					      data
					    }) => {
					      if(data.code==0){
					        this.$message({
					          message: '删除成功',
					          type: 'success',
					          duration: 1500,
					          onClose: () => {
					            this.baomingSelect()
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
					  }).catch(() => {})
			},
			//删除一级
			deletes(row) {
			  let delid = row.id
			  this.$confirm(`确定删除此条信息?`, '提示', {
			    confirmButtonText: '确定',
			    cancelButtonText: '取消',
			    type: 'warning'
			  }).then(() => {
			    this.$http({
			      url: this.$http.adornUrl(`sign/deleteSignById?ids=${delid}`),
			      method: 'post',
			      params: this.$http.adornParams({})
			    }).then(({
			      data
			    }) => {
			      if(data.code==0){
			        this.$message({
			          message: '删除成功',
			          type: 'success',
			          duration: 1500,
			          onClose: () => {
			            this.baomingSelect()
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
			  }).catch(() => {})
			},
			// 提交审核
			refuseto(row) {
				if (this.radio == 3 && this.contents == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入驳回理由',
						type: 'warning'
					})
					return
				} else {
					let ids = this.shenheId
					let status = this.radio
					let content = this.contents
					this.$http({
						url: this.$http.adornUrl(`orderTaking/auditorOrderTaking`),
						method: 'get',
						params: this.$http.adornParams({
							'id': ids,
							'status': status,
							'content': content
						})
					}).then(({
						data
					}) => {
						this.dialogFormVisible8 = false
						this.$message({
							message: '审核完成',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.radio = 0
								this.contents = ''
								this.InformationSelect()
							}
						})
					})
				}
			},
			// 修改信息弹框
			choiCompile(row) {
				console.log(row)
				
				this.renwuTitles = '修改活动'
				if (row) {
					
					this.id = row.id
					this.name = row.name
					this.details = row.details
					if(row.titleImg){
						this.titleImg = row.titleImg.split(',')
					}else{
						this.titleImg = []
					}
					if(row.img){
						this.img = row.img.split(',')
					}else{
						this.img = []
					}
					this.status = row.status
					this.pageView = row.pageView
					this.contactNum = row.contactNum
					this.activeState = row.activeState
					this.startTime = row.startTime
					this.endTime = row.endTime
					this.storeAddress = []
					this.storeAddre = row.province + '/' + row.city + '/' + row.district
					this.province = row.province
					this.city = row.city
					this.district = row.district
					this.address = row.address
					this.latitude = row.latitude
					this.longitude = row.longitude
					
					
					
					
					
				}
				this.dialogFormVisible5 = true
				
				this.getMyLocation()
			},

			// 删除信息
			choidelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('information/deleteInformationById'),
						method: 'post',
						params: this.$http.adornParams({
							'ids': row.id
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
									this.InformationSelect()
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

			// 详情跳转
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

			// 获取活动类型数据
			classSelect() {
				this.$http({
					url: this.$http.adornUrl('game/queryGameName'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					if (data.code == 0) {
						let returnData = data.data
						this.tableData = returnData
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
			// 选择类型
			gameBtn() {
				for (var i in this.homeData) {
					if (this.gameId == this.homeData[i].id) {
						if (this.homeData[i].gameDetails) {
							this.activityContent = this.homeData[i].gameDetails
						} else {
							this.activityContent = ''
						}
					}
				}
			},
			areaBtn() {
				for (var i in this.areaData) {
					if (this.areaId == this.areaData[i].areaId) {
						this.activityAddress = this.areaData[i].address
						this.province = this.areaData[i].province
						this.city = this.areaData[i].city
						this.district = this.areaData[i].district
						this.latitude = this.areaData[i].latitude
						this.longitude = this.areaData[i].longitude
						// if (this.areaData[i].gameDetails) {
						// 	this.activityContent = this.areaData[i].gameDetails
						// } else {
						// 	this.activityContent = ''
						// }
					}
				}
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
				this.tableDataLoadingB = true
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
			choideleteDe(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activityPhoto/deleteActivityPhoto'),
						method: 'post',
						params: this.$http.adornParams({
							'activityPhotoId': row.activityPhotoId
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
									this.xiangceSelect()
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
			buhuoBtns() {
				this.pageB = 1
				this.buhuoSelect()
			},
			// 捕获记录
			buhuo(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.phoneB = ''
				this.dialogFormVisibleBh = true
				this.buhuoSelect()
			},

			// 最强详情
			zuiqiang(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleZq = true
				this.zuiqiangSelect()
			},
			zuiqiangSelect() {
				this.tableDataLoadingB = true
				this.$http({
					url: this.$http.adornUrl('activity/selectMaxCatAndMouseList'),
					method: 'get',
					params: this.$http.adornParams({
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
				// this.$http({
				// 	url: this.$http.adornUrl('activityApply/selectActivityCatListByActivityList'),
				// 	method: 'get',
				// 	params: this.$http.adornParams({
				// 		'activityId': this.activityId,
				// 		'page': this.pageB,
				// 		'limit': this.limitB,
				// 	})
				// }).then(({
				// 	data
				// }) => {
				// 	// console.log('', data)
				// 	// this.tableDataLoadingB = false
				// 	// if (data.code == 0) {
				// 	// 	let returnData = data.data
				// 	// 	this.baomingData = returnData
				// 	// } else {
				// 	// 	this.$notify({
				// 	// 		title: '提示',
				// 	// 		duration: 1800,
				// 	// 		message: data.msg,
				// 	// 		type: 'warning'
				// 	// 	});
				// 	// }
				// })
			},
			// 选择结束时间
			jieshuBtn(row) {
				this.activityId = row.activityId
				this.activityDate = row.activityDate
				this.activityEndTime = ''
				this.dialogFormVisibleJssj = true

			},
			// 开始活动
			kaishi() {
				if (this.activityEndTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择活动结束时间',
						type: 'warning'
					});
					return
				}
				let date1 = new Date(this.activityDate);
				let date2 = new Date(this.activityEndTime);
				if (date1.getTime() > date2.getTime()) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '活动结束时间必须大于活动开始时间',
						type: 'warning'
					});
					return
				}
				this.$confirm(`确定开始活动?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/startActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': this.activityId,
							'activityEndTime': this.activityEndTime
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
									this.InformationSelect()
									this.dialogFormVisibleJssj = false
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
			// 取消活动
			quxiaoBtn(row) {
				this.$confirm(`确定取消活动?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/cancelActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId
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
									this.InformationSelect()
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
			// 停止报名
			tingzhi(row) {
				this.$confirm(`确定该活动停止报名?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/stopApplyActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId,
							'status': 6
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
									this.InformationSelect()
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
			// 结束活动
			jieshu(row) {
				this.$confirm(`确定结束该活动?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('information/updateInformationActivityStatus'),
						method: 'post',
						params: this.$http.adornParams({
							'activeState':3,
							'id':row.id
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
									this.InformationSelect()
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
			// 活动地图
			dituBtn(row) {
				this.$router.push({
					path: '/shifuScheduling',
					query: {
						activityId: row.activityId,
						longitude: row.activityLongitude,
						latitude: row.activityLatitude,
						areaId: row.areaId
					}
				})
			},
			// 审核弹框
			shenhedelete(row) {
				this.activityId = row.id
				this.auditContent = ''
				this.statusSh = ''
				this.dialogFormVisibleSh = true
			},
			// 确定审核
			shenheBtn() {
				if (this.statusSh == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择审核结果',
						type: 'warning'
					});
					return
				}
				if (this.statusSh == 2) {
					if (this.auditContent == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入审核理由',
							type: 'warning'
						});
						return
					}
					if (this.auditContent.length > 100) {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '审核理由最多可输入100字',
							type: 'warning'
						});
						return
					}
				}

				this.$http({
					url: this.$http.adornUrl('information/auditInformation'),
					method: 'post',
					params: this.$http.adornParams({
						'ids': this.activityId,
						'status': this.statusSh,
						'content': this.auditContent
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
								this.InformationSelect()
								this.dialogFormVisibleSh = false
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
			// 聊天内容
			complainDetails(row) {
				this.pageB = 1
				this.activityId = row.activityId
				this.neirongSelect(this.activityId)
				this.dialogFormVisible = true
			},
			select1() {
				this.pageB = 1
				this.neirongSelect(this.activityId)
			},
			// 重置
			cleans1() {
				this.content = ''
				this.pageB = 1
				this.neirongSelect(this.activityId)
			},
			// 获取聊天内容列表
			neirongSelect(activityId) {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('activityChat/selectChatContent'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'activityId': this.activityId,
						'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.userData = returnData
				})
			},
			//删除聊天
			deleteuser(row) {
				// let delid = row.userId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(
							'activityChat/deleteChatContentById?activityChatContentId=' + row
							.activityChatContentId),
						method: 'post',
						params: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.neirongSelect(this.activityId)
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
			// 是否开启发布游戏活动
			xianshi() {
				this.$http({
					url: this.$http.adornUrl('app/common/type/837'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.value == '是') {
							this.isFabuGame = 1
						} else {
							this.isFabuGame = 2
						}
					}
				})
				this.$http({
					url: this.$http.adornUrl('app/common/type/838'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.value == '是') {
							this.isBaomingfei = 1
						} else {
							this.isBaomingfei = 2
						}
					}
				})
			},
			// 围栏地图
			selectWl(row) {
				if (row) {
					this.$router.push({
						path: '/riderSchedulingFw',
						query: {
							contexts: JSON.stringify(row),
							from: 'loc'
						}
					})
				}
			},
			// 切换地址类型
			xjdzBtn() {
				this.storeAddre = '请选择省市区'
				this.province = ''
				this.city = ''
				this.district = ''
				this.activityAddress = ''
				this.latitude = ''
				this.longitude = ''
				if (this.activityType == 2) {
					this.areaId = ''
					let data = {
						key: "ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75", //申请的密钥
						output: "jsonp",
					};
					let url = "https://apis.map.qq.com/ws/location/v1/ip"
					this.$jsonp(url, data).then(res => {
						console.log('获取Ip定位成功----', res.result.location)
						this.longitude = res.result.location.lng
						this.latitude = res.result.location.lat

					}).catch(err => {
						this.$toast('获取Ip定位失败--', err.message)
					})
					this.getMyLocation()
				}
			},
			// 新建地址
			addmissionNoticeToDz() {
				if (this.addressName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入地址名称',
						type: 'warning'
					});
					return
				}
				if (this.isEnable === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择状态',
						type: 'warning'
					});
					return
				}
				if (this.remarks == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入备注',
						type: 'warning'
					});
					return
				}
				if (this.province == '' || this.city == '' || this.district == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择集合点地区',
						type: 'warning'
					});
					return
				}
				if (this.address == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入集合点详细地址',
						type: 'warning'
					});
					return
				}
				if (this.latitude == '' && this.longitude == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '经度或纬度不能为空',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/banArea/saveBanArea'),
					method: 'post',
					// params: this.$http.adornParams({
					data: this.$http.adornData({
						// 'points': this.points,
						'isEnable': this.isEnable,
						'remarks': this.remarks,
						'areaId': this.areaId,
						'addressName': this.addressName,
						'province': this.province,
						'city': this.city,
						'district': this.district,
						'address': this.address,
						'latitude': this.latitude,
						'longitude': this.longitude,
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
								this.dialogFormVisibleDz = false
								this.areaSelect()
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
			// 商家弹框
			shopselect() {
				this.pageB = 1
				this.phoneB = ''
				this.shopNameB = ''

				this.dialogFormVisibleBh = true
				this.buhuoSelect()
			},
			buhuoSelect() {
				this.tableDataLoadingB = true
				this.$http({    //tearoom/selectTearoomList?page=1&limit=10&tearoomName=&userName=&city=&status=
					url: this.$http.adornUrl('tearoom/selectTearoomList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'userName': this.userNameT,
						// 'phone': this.phoneB,
						'tearoomName': this.shopNameB,
						'status': '',
						'city': '',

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
			xzShop(row) {
				
				this.shopName = row.tearoomName
				this.shopId = row.tearoomId
				this.province = row.tearoomProvince
				this.city = row.tearoomCity
				this.district = row.tearoomDistrict
				this.activityAddress = row.tearoomAddress
				this.latitude = row.tearoomLatitude
				this.longitude = row.tearoomLongitude
				this.userIdss = row.userId
				this.dialogFormVisibleBh = false
			},
			paymentTypeNtm() {
				if (this.paymentType == 2) {
					this.price = 0
					this.girlPrice = 0
				}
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
					var datas = {
						vipName:'非会员用户',
						vipIndex:0,
					}
					this.tableDataVip.push(datas)
				})
			},
			// 修改进度
			jindu(row){
			  this.shenheId = row.id
			  this.jindus = row.activeState
			  this.dialogFormVisible12 = true
			},
			// 确认修改进度
			huodongjindu(){
			  if (this.jindus ==-2) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择进度',
						type: 'warning'
					})
					return
				} else{
			    this.$http({
			      url: this.$http.adornUrl('information/updateInformationActivityStatus'),
			      method: 'post',
			      params: this.$http.adornParams({
			        'id': this.shenheId,
			        'activeState': this.jindus
			      })
			    }).then(({
			      data
			    }) => {
			      if(data.code==0){
			        this.$message({
			        	message: '操作成功',
			        	type: 'success',
			        	duration: 1500,
			        	onClose: () => {
			        		this.dialogFormVisible12 = false
			        		this.InformationSelect()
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
			  }
			},
			// 导出
			exportBtn() {
				
				this.$http({
					url: this.$http.adornUrl('sign/excelSignList'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'informationId': this.activityId,
						'nickName': '',
						'integralStatus': '',
						'status': '',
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
						elink.download = '报名列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 修改状态
			change(row) {
				this.$http({
					url: this.$http.adornUrl('information/updateInformation'),
					method: 'post',
					data: this.$http.adornData({
						'id': row.id,
						'status': row.status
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
								this.InformationSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.InformationSelect()
							}
						})
					}
				})
			},
		},
		mounted() {
			this.InformationSelect()
			// this.homeSelect()
			// this.homeSelectT()
			// this.areaSelect()
			// this.xianshi()
		}
	}
</script>

<style scoped>
.locality-page {
	overflow-x: hidden;
}

.locality-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.locality-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.locality-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.locality-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.locality-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.locality-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.locality-page__filter-input {
	width: 200px;
}

.locality-page__filter-select {
	width: 150px;
}

.locality-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.locality-page__table-card {
	margin-bottom: 0;
}

.locality-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.locality-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.locality-page >>> .el-table td,
.locality-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.locality-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.locality-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.locality-page >>> .el-input__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.locality-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.locality-page__filter-item {
		width: 100%;
	}

	.locality-page__filter-input,
	.locality-page__filter-select {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.locality-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
		flex-wrap: wrap;
	}
}
</style>

<style>
	.customWidth {
		width: 80% !important;
	}

	.adver_main.box {
		display: block;
		max-width: 100%;
		text-align: center;
		border: 1px dotted rgba(67, 79, 103, .4);
	}

	.cards {
		padding: 0 8px;
		margin-bottom: 15px;
	}

	.adver_main.box a {
		display: flex;
		justify-content: center;
		height: 150px;
		line-height: 150px;
		text-decoration: none
	}

	.bannerManin {
		border: 1px solid #e8e8e8;
		font-size: 14px;
		padding: 0 24px;
		display: flex;
		justify-content: center;
		align-items: center;
		height: 113px;
		color: rgba(0, 0, 0, .65);
	}

	.bannerManin span {
		display: inline-block;
		margin-left: 5px;
	}

	.bannerManin img {
		width: 48px;
		height: 48px;
		border-radius: 50%;
	}

	.bannerbtn {
		display: flex;
		border-top: none !important;
		border: 1px solid #e8e8e8;
		padding: 11px;
		font-size: 14px;
		color: #ff3530;
	}

	.bannerbtn a {
		flex: 1;
		text-align: center;
		color: #ff3530 !important;
		text-decoration: none;
	}

	.imgs {
		position: relative;
		border-radius: 6px;
		width: 148px;
		height: 148px;
		margin-right: 10px;
		display: inline-block;
	}

	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}

	.dels .el-icon-delete {
		line-height: 148px;
		padding-left: 58px;
		font-size: 25px;
		color: #fff;
	}

	.imgs:hover .dels {
		width: 100%;
		height: 100%;
		background: #000;
		display: block;
		opacity: 0.5;
	}

	.bqList {
		padding: 4px 14px;
		margin: 4px;
		border: 1px solid #efefef;
		font-size: 12px;
		color: #999;
		border-radius: 4px;
		margin-right: 15px;
	}

	.delss {
		display: none;
		position: relative;
	}

	.delss .el-icon-delete {
		position: absolute;
		top: 0;
	}

	.bqList:hover .delss {
		display: initial;
		opacity: 0.5;

	}

	.tj {
		padding: 6px !important;
		margin: 4px;
		font-size: 12px;
		border: 1px solid #ccc;
		border-radius: 4px;
	}

	.biaoqianCla {
		position: relative;
		width: 90px;
		height: 75px;
		display: inline-block;
		padding: 10px;
		box-shadow: 0px 0px 7px #999;
		margin: 5px;
	}
	._divs{
		> p{
			width: 100%;
			> img{
		width: 100%!important;
	}
		}
	}
</style>