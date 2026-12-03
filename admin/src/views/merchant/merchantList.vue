<template>
	<div class="merchant-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">商家管理</span>
			<h1 class="merchant-list-page__title">公司列表</h1>
			<p class="merchant-list-page__desc">管理入驻企业信息，支持按状态、类型、地区及联系人筛选，可进行审核、编辑与删除</p>
		</div>

		<div class="nf-filter-card">
			<div class="merchant-list-page__filter-header">筛选条件</div>
			<div class="merchant-list-page__filter-body">
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">状态</span>
					<el-select class="merchant-list-page__filter-select" v-model="statusT" placeholder="请选择状态" @change="selectList()">
						<el-option v-for="item in statuss" :key="item.value" :label="item.title" :value="item.id"></el-option>
					</el-select>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">企业类型</span>
					<el-select class="merchant-list-page__filter-select" v-model="companyTypeT" placeholder="请选择类型" @change="selectList()">
						<el-option v-for="item in statussList" :key="item.value" :label="item.title" :value="item.id"></el-option>
					</el-select>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">服务类型</span>
					<el-select class="merchant-list-page__filter-select" v-model="companyServiceTypeT" placeholder="请选择服务类型" @change="selectList()">
						<el-option v-for="(item,index) in qiyeTypeList" :key="index" :label="item" :value="item"></el-option>
					</el-select>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">公司名称</span>
					<el-input class="merchant-list-page__filter-input" @keydown.enter.native="selectList" clearable placeholder="请输入公司名称" v-model="storeNameT"></el-input>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">用户昵称</span>
					<el-input class="merchant-list-page__filter-input" @keydown.enter.native="selectList" clearable placeholder="请输入用户昵称" v-model="userNameT"></el-input>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">联系人</span>
					<el-input class="merchant-list-page__filter-input" @keydown.enter.native="selectList" clearable placeholder="请输入联系人" v-model="companyUserNameT"></el-input>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">省份</span>
					<el-input class="merchant-list-page__filter-input" @keydown.enter.native="selectList" clearable placeholder="请输入省份" v-model="companyProvinceT"></el-input>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">城市</span>
					<el-input class="merchant-list-page__filter-input" @keydown.enter.native="selectList" clearable placeholder="请输入城市" v-model="companyCityT"></el-input>
				</div>
				<div class="merchant-list-page__filter-item">
					<span class="merchant-list-page__filter-label">区县</span>
					<el-input class="merchant-list-page__filter-input" @keydown.enter.native="selectList" clearable placeholder="请输入区县" v-model="companyDistrictT"></el-input>
				</div>
				<div class="merchant-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="selectList">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button size="small" type="primary" icon="el-icon-plus" @click="addtea()">添加</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card merchant-list-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
			<el-table-column fixed="left" prop="companyId" label="编号" width="80">
			</el-table-column>
			<el-table-column prop="nickname" label="用户昵称" width="120" fixed="left">
				<template slot-scope="scope">
					<span class="merchant-list-page__link" @click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="companyType" label="企业类型" width="80">
				<template slot-scope="scope">
					<span class="merchant-list-page__tag" v-if="scope.row.companyType == 1">普通</span>
					<span class="merchant-list-page__tag merchant-list-page__tag--success" v-if="scope.row.companyType == 2">理事</span>
				</template>
			</el-table-column>
			<el-table-column prop="companyServiceType" label="服务类型" width="120">
			</el-table-column>
			<el-table-column prop="companyName" fixed="left" label="公司名称" width="120">
			</el-table-column>
			<el-table-column prop="companyUserName" fixed="left" label="联系人" width="120">
			</el-table-column>
			<el-table-column prop="companyUserPhone" fixed="left" label="电话" width="120">
			</el-table-column>
			<el-table-column prop="companyCoverImg" label="封面图">
				<template slot-scope="scope">
					<span v-if="scope.row.companyCoverImg == null">暂无图片</span>
					<img v-else :src="scope.row.companyCoverImg" alt="" width="40" height="40">
				</template>
			</el-table-column>
			<el-table-column prop="companyDetailsImg" label="详情图" width="200">
				<template slot-scope="scope">
					<div v-if="scope.row.companyDetailsImg">
						<span v-for="(item,index) in scope.row.companyDetailsImg.split(',')">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="" slot="reference">
								<img style="width: 300px; height: 300px" :src="item" alt="">
							</el-popover>
						</span>
					</div>
				</template>
			</el-table-column>
			
			<el-table-column prop="store_address" label="公司地址" width="200">
				<template slot-scope="scope">
					<div>
						{{scope.row.companyProvince}}{{scope.row.companyCity}}{{scope.row.companyDistrict}}{{scope.row.companyAddress}}
					</div>
					<div>经度：{{scope.row.longitude ? scope.row.longitude : '未绑定'}}</div>
					<div>纬度：{{scope.row.latitude ? scope.row.latitude : '未绑定'}}</div>
				</template>
			</el-table-column>
			<el-table-column prop="companyDetails" label="公司介绍" width="200">
			</el-table-column>
			<el-table-column prop="companyDetails" label="其他联系信息">
				<template slot-scope="scope">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document"
						@click="qitaBtn(scope.row)">查看</el-button>

				</template>
			</el-table-column>
			<el-table-column prop="status" fixed="right" label="状态" width="80">
				<template slot-scope="scope">
					<span class="merchant-list-page__tag" v-if="scope.row.status == 1">待审核</span>
					<span class="merchant-list-page__tag merchant-list-page__tag--success" v-if="scope.row.status == 2">通过</span>
					<span class="merchant-list-page__tag merchant-list-page__tag--danger" v-if="scope.row.status == 3">拒绝</span>
					<!-- <el-switch v-model="scope.row.ban_status" @change="change(scope.row.ban_status,scope.row)"
						:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
						inactive-color="#ff4949">
					</el-switch> -->
				</template>
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="160">
			</el-table-column>
			<el-table-column label="操作" width="100" fixed="right">
				<template slot-scope="scope">
					<el-button style='margin:5px;'  v-if="scope.row.status == 1" size="mini" type="primary" plain @click="shenhedelete(scope.row)">审核</el-button>
					<el-button style='margin:5px;' size="mini" type="primary" @click="addtea(scope.row)">修改</el-button>
					<el-button type="warning" size="mini" @click="handcilckDel(scope.row)"
						style='margin:5px;'>删除</el-button>
				</template>
			</el-table-column>
		</el-table>
			<div class="merchant-list-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</div>
		<!-- 审核  -->
		<el-dialog title="审核" :visible.sync="dialogFormVisibleSh" center width="60%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
				<el-radio-group v-model="statusSh">
					<el-radio :label="2">通过</el-radio>
					<el-radio :label="3">拒绝</el-radio>
				</el-radio-group>
			</div>
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核理由：</span>
				<el-input v-model="auditContent" style="width:50%;" placeholder="请输入审核理由" type="textarea"
					:rows="3"></el-input>
			</div> -->
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisibleSh=false">取 消</el-button>
				<el-button type="primary" @click="shenheBtn()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 添加弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible1" center width="80%">
			<el-form>
				<div class="shop_item">
					<div class="shop_content" style="max-width: 800px;margin: auto;">
						<div class="content_item" style="margin-bottom: 10px;">
							<div style="display: flex;align-items: center;margin: 2% 0;">
								<span style="display: inline-block;text-align: left;width: 120px;">封面图：</span>
								<div
									style="width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
									<el-upload class="avatar-uploader" v-model="companyCoverImg"
										:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
										:on-success="handleAvatarSuccess3">
										<img v-if="companyCoverImg" :src="companyCoverImg" class="avatar"
											style="width: 148px;height: 148px;border-radius:6px;" />
										<i v-else class="el-icon-plus avatar-uploader-icon"
											style="font-size: 28px;color: #8c939d"></i>
									</el-upload>
								</div>
							</div>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<div style="display: flex;align-items: center;margin: 2% 0;">
								<span style="display: inline-block;text-align: left;width: 120px;">详情图：</span>
								<div style="display: flex;">
									<div v-for="(item,index) of companyDetailsImg" :key="index"
										style="display: inline-block;">
										<div style="position: relative;margin: 5px;">
											<img :src="item" class="avatar"
												style="width:148px;height: 148px;border-radius: 6px;" />
											<div @click="clear(index)" class="divhove" v-if="companyDetailsImg">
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
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;display: inline-block;text-align: left;">绑定用户：</span>
							<el-input v-model="userName" @focus="userselect()" style="width:50%;" class="margin15"
								placeholder="请选择绑定用户">
							</el-input>
						</div>
						
						
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;text-align: left;display:inline-block;">企业类型:</span>
							<el-radio-group v-model="companyType">
								<el-radio :label="1">普通</el-radio>
								<el-radio :label="2">理事</el-radio>
							</el-radio-group>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;text-align: left;display:inline-block;">服务类型:</span>
							<el-radio-group v-model="companyServiceType">
								<el-radio v-for="(item,index) in qiyeTypeList" :key="index" :label="item">{{item}}</el-radio>
							</el-radio-group>
							
						</div>
						
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;text-align: left;display:inline-block;">公司名称:</span>
							<el-input style="width:50%;" class="margin15" placeholder="请输入公司名称" v-model="companyName"
								autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;text-align: left;display:inline-block;">联系人:</span>
							<el-input style="width:50%;" class="margin15" placeholder="请输入联系人" v-model="companyUserName"
								autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;text-align: left;display:inline-block;">电话:</span>
							<el-input style="width:50%;" class="margin15" placeholder="请输入电话" v-model="companyUserPhone"
								autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="width: 120px;text-align: left;display:inline-block;">公司介绍:</span>
							<el-input style="width:50%;" class="margin15" placeholder="请输入公司介绍" v-model="companyDetails"
								autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">其他联系信息:</span>
							<el-button type="primary" plain size="mini" @click="addNotice(-1)">+ 添加</el-button>
							<div v-if="companyPeopleList.length>0">
								<div style="display: inline-block;width: auto;width: 100%;">
									<div v-for="(item,index) in companyPeopleList" :key="index"
										style="box-shadow: 0px 0px 10px 0px #ebdfdf;margin: 10px;padding: 10px;width: 400px;display: inline-block;">
										<div>
											<span
												style="display: inline-block;width: 120px;text-align: right;color: #666;font-size: 16px;">联系岗位：</span>
											<span
												style="display: inline-block;color: #999;font-size: 16px;position: relative; width: 230px;">{{item.companyPositionName}}
												<i class="el-icon-edit" :underline="false"
													@click="addNotice(index,item)"
													style="color: #13ce66;position: absolute;right: 30px;"></i>
												<i class="el-icon-delete" :underline="false" @click="bqClose(index)"
													style="position: absolute;right: 0;"></i>
											</span>
										</div>
										<div>
											<span
												style="display: inline-block;width: 120px;text-align: right;color: #666;font-size: 16px;">联系人姓名：</span>
											<span
												style="display: inline-block;text-align: right;color: #999;font-size: 16px;">{{item.companyPositionUserName}}</span>
										</div>
										<div>
											<span
												style="display: inline-block;width: 120px;text-align: right;color: #666;font-size: 16px;">联系电话：</span>
											<span
												style="display: inline-block;text-align: right;color: #999;font-size: 16px;">{{item.companyPositionPhone}}</span>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span span style="display: inline-block;text-align: left;width: 120px;">城市：</span>
							<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddr"
								v-model="storeAddress" :placeholder="storeAddre" @change="handleChange55"
								:value="storeAddre">
							</el-cascader>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">详细地址:</span>
							<el-input style="width:50%;" class="margin15" placeholder="请输入详细地址" v-model="companyAddress"
								autosize @keydown.enter.native="selectDz"></el-input>
							<el-button type="info" plain @click="selectDz()">获取经纬度</el-button>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">经度:</span>
							<el-input style="width:50%;" class="margin15" disabled placeholder="请输入经度"
								v-model="tearoomLatitude" autosize></el-input>
						</div>
						<div class="content_item" style="margin-bottom: 10px;">
							<span style="display: inline-block;text-align: left;width: 120px;">纬度:</span>
							<el-input style="width:50%;" class="margin15" disabled placeholder="请输入纬度"
								v-model="tearoomLongitude" autosize></el-input>
						</div>
						<div>
							<div id="container1" style="width:80%;height:500px;margin-left: 10%;"></div>
						</div>
					</div>
				</div>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="addteaclassroom()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center>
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
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclose">
					重置
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.list">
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
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right'>
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="confirm(scope.row)">确定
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

		<el-dialog :title="title" :visible.sync="dialogFormVisibleKt2" center width="700px">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">联系岗位：</span>
				<el-input style="width:50%;" v-model="companyPositionName" placeholder="请输入联系岗位"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">联系人姓名：</span>
				<el-input style="width:50%;" v-model="companyPositionUserName" placeholder="请输入联系人姓名"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">联系电话：</span>
				<el-input style="width:50%;" v-model="companyPositionPhone" placeholder="请输入联系电话"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleKt2 = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 其他信息  -->
		<el-dialog title="其他信息" :visible.sync="dialogFormVisibleKt3" center width="900px">
			<div v-if="companyPeopleList.length>0">
				<div style="display: inline-block;width: auto;">
					<div v-for="(item,index) in companyPeopleList" :key="index"
						style="box-shadow: 0px 0px 10px 0px #ebdfdf;margin: 10px;padding: 10px;width: 400px;display: inline-block;">
						<div>
							<span
								style="display: inline-block;width: 120px;text-align: right;color: #666;font-size: 16px;">联系岗位：</span>
							<span
								style="display: inline-block;color: #999;font-size: 16px;position: relative; width: 230px;">{{item.companyPositionName}}
								<!-- <i class="el-icon-edit" :underline="false" @click="addNotice(index,item)" style="color: #13ce66;position: absolute;right: 30px;"></i>
								<i class="el-icon-delete" :underline="false" @click="bqClose(index)" style="position: absolute;right: 0;"></i> -->
							</span>
						</div>
						<div>
							<span
								style="display: inline-block;width: 120px;text-align: right;color: #666;font-size: 16px;">联系人姓名：</span>
							<span
								style="display: inline-block;text-align: right;color: #999;font-size: 16px;">{{item.companyPositionUserName}}</span>
						</div>
						<div>
							<span
								style="display: inline-block;width: 120px;text-align: right;color: #666;font-size: 16px;">联系电话：</span>
							<span
								style="display: inline-block;text-align: right;color: #999;font-size: 16px;">{{item.companyPositionPhone}}</span>
						</div>
					</div>
				</div>
			</div>
		</el-dialog>
	</div>
</template>

<script>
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
	var geocoder, map, markersArray = [];
	export default {
		data() {
			return {
				tearoomAddress: '',
				tearoomLatitude: '',
				tearoomLongitude: '',
				tearoomProvince: '',
				options: regionData,
				tearoomCity: '',
				tearoomDistrict: '',
				storeAddress: [],
				storeAddre: '请选择城市',
				storephone: '',
				tearoomTitleImage: '',
				tearoomCoverImage: [],
				storeNameT: '',
				userNameT: '',
				companyTypeT:'',
				companyServiceTypeT:'',
				companyUserNameT:'',
				companyProvinceT:'',
				companyCityT:'',
				companyDistrictT:'',
				statusT: '',
				statuss: [{ // 1待审核  1通过  2拒绝
						id: '',
						title: '全部'
					},
					{
						id: 1,
						title: '待审核'
					},
					{
						id: 2,
						title: '通过'
					},
					{
						id: 3,
						title: '拒绝'
					},
				],
				statussList:[
					{
							id: '',
							title: '全部'
						},
						{
							id: 1,
							title: '普通'
						},
						{
							id: 2,
							title: '理事'
						},
				],
				shipAddress: '',
				margin_charge: '',
				banstatus: '',
				tearoomLabel: [],
				bq: '',
				img: '',
				store_time: '',
				startTime: '',
				endTime: '',
				size: 10,
				page: 1,
				tearoomName: '',
				moneyScope: '',
				isReserve: '',
				
				form: {
					storeId: '',
					merchantId: '',
					tearoomName: '',
					tearoomTitleImage: '',
					shipAddress: '',
					refundAddress: '',
					refundContact: '',
					refundMobile: '',
					createTime: ''
				},
				isshop: true,
				formLabelWidth: '200px',
				tableDataLoading: true,
				dialogFormVisible: false,
				dialogFormVisible1: false,
				tableData: [],
				openValue: 1,
				closeValue: 2,

				userId: '',
				phone1: '',
				nickName: '',
				nickName1: '', //门店用户
				nickName2: '',
				nickName3: '', //团长用户
				userIds: {}, //用户列表
				size1: 10,
				page1: 1,
				dialogFormVisible3: false,
				tableDataLoading4: false,

				cashPledge: '',
				hourPrice: '',
				minutePrice: '',
				subscription: '',
				keyCode: '',

				tearoomId: '',
				tableDataKt: {},
				tableDataLoadingKt: false,
				dialogFormVisibleKt2: false,
				openValue: 1,
				closeValue: 2,

				roomId: '',
				roomType: '',
				roomName: '',
				roomNo: '',
				isOpen: 2,
				token: '',
				id: '',
				title: '',
				limit: 10,
				yyToken: '',
				yyId: '',
				wifiNo: '',
				wifiPwd: '',
				rate: '',

				companyId: 1,
				companyType:'',
				companyServiceType:'',
				companyName: "", //公司名称
				companyUserName: "", //联系人
				companyUserPhone: "", //电话
				companyProvince: "", //省
				companyCity: "", //市
				companyDistrict: "", //区
				companyAddress: "", //详细地址
				companyCoverImg: "", //封面图
				companyDetailsImg: "", //详情图
				companyDetails: "", //公司介绍
				status: 1, //状态 1待审核 2通过 3拒绝
				userId: 1, //用户id
				companyPeopleList: [],

				companyPositionId: 1,
				companyPositionName: "", //公司岗位名称
				companyPositionUserName: "", //岗位用户名
				companyPositionPhone: "", //用户电话
				userName: "",
				phone: "",
				indexType: '',
				titles: '',
				dialogFormVisibleKt3: false,
				dialogFormVisibleSh: false,
				activityId:'',
				auditContent:'',
				statusSh:'',
				datas:{},
				qiyeTypeList:[],

			}
		},
		methods: {
			//上传成功
			handleAvatarSuccess3(file, fileList) {
				console.log(file)
				this.companyCoverImg = file.data
			},
			// 图标上传
			handleAvatarSuccess1(file) {
				this.img = file.data;
			},
			// 图标上传
			handleAvatarSuccess2(file) {
				this.form.img = file.data;
			},
			//上传成功
			handleUploadSuccess(file, fileList) {
				this.companyDetailsImg.push(file.data)
			},
			handleChange(e) {
				console.log(e)
				// this.hideUpload = fileList.length >= this.limit;
			},
			handleRemove(file, fileList) {
				this.hideUpload = fileList.length >= this.limit;
			},
			// 删除
			clear(index) {
				this.companyDetailsImg.splice(index, 1);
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
			handleSizeChange(val) {
				this.size = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange2(val) {
				this.size1 = val
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.page1 = val
				this.userClass()
			},
			selectTrigger() {
				this.dataSelect()
			},
			// 查询
			selectList() {
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.storeNameT = ''
				this.userNameT = ''
				this.statusT = ''
				this.companyUserNameT = ''
				this.companyProvinceT = ''
				this.companyCityT = ''
				this.companyDistrictT = ''
				this.companyTypeT = ''
				this.companyServiceTypeT = ''
				this.dataSelect()
			},
			
			// 封禁/解封
			deblocking(row, index) {
				if (index == 1) {
					this.banStatus = 2
				} else if (index == 2) {
					this.banStatus = 3
				} else {
					this.banStatus = 1
				}
				this.$confirm(`确定执行此操作?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('tearoom/updateTearoom'),
						method: 'post',
						data: this.$http.adornParams({
							'tearoomId': row.tearoomId,
							'status': this.banStatus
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
						}
					})
				}).catch(() => {})
			},

			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('company/selectCompanyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'companyName': this.storeNameT,
						'companyUserName': this.companyUserNameT,
						'companyCity': this.companyCityT,
						'status': this.statusT,
						'companyProvince': this.companyProvinceT,
						'companyDistrict': this.companyDistrictT,
						'userName': this.userNameT,
						'companyType': this.companyTypeT,
						'companyServiceType': this.companyServiceTypeT,
						
						
						
						
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
			// 修改状态
			change(val, row) {
				this.$http({
					url: this.$http.adornUrl('admin/storecomplain/status_store'),
					method: 'post',
					params: this.$http.adornParams({
						'store_id': row.store_id,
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
								this.dataSelect()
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
					this.tearoomLabel.push(this.bq)
					this.bq = ''
				}
			},
			// 删除标签
			bqClose(index) {
				this.companyPeopleList.splice(index, 1);
			},
			// 获取省市区
			handleChange55(value) {
				console.log(this.$refs['cascaderAddr'].currentLabels)
				value = this.$refs['cascaderAddr'].currentLabels
				if (value) {

					this.companyProvince = value[0]
					this.companyCity = value[1]
					this.companyDistrict = value[2]
					// this.form.city = value[1]
					if (this.companyCity == '市辖区') {
						this.companyCity = this.companyProvince
					}
				}
			},
			addtea(row) {
				if (row) {
					this.titles = '修改'

					this.companyId = row.companyId
					this.companyName = row.companyName
					this.companyUserName = row.companyUserName
					this.companyUserPhone = row.companyUserPhone
					this.companyProvince = row.companyProvince
					this.companyCity = row.companyCity
					this.companyDistrict = row.companyDistrict
					this.companyAddress = row.companyAddress
					this.companyCoverImg = row.companyCoverImg
					if (row.companyDetailsImg) {
						this.companyDetailsImg = row.companyDetailsImg.split(',')
					} else {
						this.companyDetailsImg = []
					}
					this.companyType = row.companyType
					if (row.companyServiceType) {
						this.companyServiceType = row.companyServiceType
					} else {
						this.companyServiceType = ''
					}
					

					this.companyDetails = row.companyDetails
					this.status = row.status
					this.userId = row.userId
					if (row.companyPeopleList) {
						this.companyPeopleList = row.companyPeopleList
					} else {
						this.companyPeopleList = []
					}
					this.userName = row.userName
					this.phone = row.phone
					this.storeAddress = []
					this.storeAddre = this.companyProvince + '/' + this.companyCity + '/' + this.companyDistrict

					this.companyPositionId = ''
					this.companyPositionName = ''
					this.companyPositionUserName = ''
					this.companyPositionPhone = ''
					this.tearoomLatitude = row.latitude
					this.tearoomLongitude = row.longitude

				} else {
					this.titles = '添加'
					this.storeAddress = []
					this.storeAddre = '请选择城市'

					this.companyId = ''
					this.companyName = ''
					this.companyUserName = ''
					this.companyUserPhone = ''
					this.companyProvince = ''
					this.companyCity = ''
					this.companyDistrict = ''
					this.companyAddress = ''
					this.companyCoverImg = ''
					this.companyDetailsImg = []
					this.companyDetails = ''
					this.status = 2
					this.userId = ''
					this.companyPeopleList = []
					this.companyType = ''
					this.companyServiceType = ''
					
					

					this.companyPositionId = ''
					this.companyPositionName = ''
					this.companyPositionUserName = ''
					this.companyPositionPhone = ''
					this.userName = ''
					this.phone = ''
					this.tearoomLatitude = ''
					this.tearoomLongitude = ''
				}

				this.xianshi()
				this.getMyLocation();
				this.dialogFormVisible1 = true
			},
			addteaclassroom() {
			

				if (this.companyCoverImg == '') {
					this.$notify({
						message: '请添加封面图',
						type: 'error',
						duration: 1500
					})
					return
				}
				if (this.companyDetailsImg.length == 0) {
					this.$notify({
						message: '请添加详情图',
						type: 'error',
						duration: 1500
					})
					return
				}
				
				if (this.companyName == '') {
					this.$notify({
						message: '请填写公司名称',
						type: 'error',
						duration: 1500
					})
					return
				}
				if (this.companyUserName == '') {
					this.$notify({
						message: '请填写联系人',
						type: 'error',
						duration: 1500
					})
					return
				}
				if (this.companyUserPhone == '') {
					this.$notify({
						message: '请填写电话',
						type: 'error',
						duration: 1500
					})
					return
				}
				if (this.companyAddress == '') {
					this.$notify({
						message: '请完善公司位置,获取经纬度',
						type: 'error',
						duration: 1500
					})
					return
				}
				if (this.companyDetails == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请填写公司介绍',
						type: 'warning'
					})
					return
				}
				if (this.companyType == ''||this.companyType==null) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择企业类型',
						type: 'warning'
					})
					return
				}

				if (this.companyServiceType==''||this.companyServiceType==null) {
					this.$notify({
						message: '请选择服务类型',
						type: 'warning',
						duration: 1500
					})
					return
				}
				
				if (this.titles == '添加') {
					var url = 'company/insertCompany'
				} else {
					var url = 'company/updateCompany'
				}

				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornParams({
						'companyId': this.companyId,
						'companyName': this.companyName,
						'companyUserName': this.companyUserName,
						'companyUserPhone': this.companyUserPhone,
						'companyProvince': this.companyProvince,
						'companyCity': this.companyCity,
						'companyDistrict': this.companyDistrict,
						'companyAddress': this.companyAddress,
						'companyCoverImg': this.companyCoverImg,
						'companyDetailsImg': this.companyDetailsImg.toString(),
						'companyDetails': this.companyDetails,
						'status': this.status,
						'userId': this.userId,
						'companyPeopleList': this.companyPeopleList,
						'longitude': this.longitude,
						'latitude': this.tearoomLatitude,
						'longitude': this.tearoomLongitude,
						'companyType': this.companyType,
						'companyServiceType': this.companyServiceType,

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
								this.dialogFormVisible1 = false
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
			},
			// 删除
			handcilckDel(row) {
				this.$confirm(`确定要删除该数据?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('company/deleteCompany'),
						method: 'post',
						params: this.$http.adornParams({
							'companyId': row.companyId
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
			//定位获得当前位置信息
			getMyLocation() {
				var geolocation = new qq.maps.Geolocation("ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75", "来点小收入");
				geolocation.getIpLocation(this.showPosition, this.showErr);
				// geolocation.getLocation(this.showPosition, this.showErr);//或者用getLocation精确度比较高
			},
			showPosition(position) {
				console.log(position);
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
				var myLatlng = new qq.maps.LatLng(this.tearoomLatitude, this.tearoomLongitude);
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
				if (that.tearoomLongitude == '') {
					var center = new qq.maps.LatLng(34.34281541842994, 108.93970884382725);
				} else {
					var center = new qq.maps.LatLng(that.tearoomLatitude, that.tearoomLongitude);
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
					that.tearoomLongitude = event.latLng.getLng(); // 经度
					that.tearoomLatitude = event.latLng.getLat(); // 纬度
					jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event
						.latLng
						.getLng() + '&key=ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75&get_poi=1&output=jsonp', {
							myCustomUrlParam: 'veryNice'
						}).then(response => {
						console.log('response', response)
						that.companyAddress = response.result.formatted_addresses.recommend
						that.companyProvince = response.result.ad_info.province
						that.companyCity = response.result.ad_info.city
						that.companyDistrict = response.result.ad_info.district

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
					var marker = new qq.maps.Marker({
						map: map,
						position: event.latLng
					});
					markersArray.push(marker);
				});
				geocoder = new qq.maps.Geocoder({
					complete: function(result) {
						console.log(result);
						that.tearoomLongitude = result.detail.location.lng;
						that.tearoomLatitude = result.detail.location.lat;
						map.setCenter(result.detail.location);
						var marker = new qq.maps.Marker({
							map: map,
							position: result.detail.location
						});
						markersArray.push(marker);
					}
				});
			},
			// 地图定位
			selectDz() {

				console.log('搜索地址：', this.companyProvince + this.companyCity + this.companyDistrict + this.companyAddress)
				var addr = this.companyProvince + this.companyCity + this.companyDistrict + this.companyAddress //
				let that = this
				jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + addr +
					'&key=ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75&get_poi=1&output=jsonp', {
						myCustomUrlParam: 'veryNice'
					}).then(response => {
					// handle success
					console.log('response', response)
					that.tearoomLongitude = response.result.location.lng; // 经度
					that.tearoomLatitude = response.result.location.lat; // 纬度
					// that.address = response.result.title
					that.setMap()
				}).catch(error => {
					// handle error
				}).then(() => {
					// always executed
				});
			},
			// 获取用户列表弹框
			userselect() {
				this.dialogFormVisible3 = true
				this.tableDataLoading4 = true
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
				this.userName = row.userName
				this.dialogFormVisible3 = false
			},
			// 空调弹框
			merchLook(row) {
				console.log(row)
				this.tearoomId = row.tearoomId
				this.dataSelectKt()
				this.dialogFormVisible = true

			},
			// 空调 数据列表
			dataSelectKt() {
				this.tableDataLoadingKt = true
				this.$http({
					url: this.$http.adornUrl('room/selectRoomList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'companyName': this.storeNameT,
						'userName':'',
						'companyUserName': '',
						'companyCity':'',
						'status':'',

					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingKt = false
					let returnData = data.data
					this.tableDataKt = returnData
				})
			},
			addNotice(index, row) {
				this.indexType = index
				if (row) {
					this.title = '修改'
					this.companyPositionId = row.companyPositionId
					this.companyPositionName = row.companyPositionName
					this.companyPositionUserName = row.companyPositionUserName
					this.companyPositionPhone = row.companyPositionPhone
				} else {
					this.title = '添加'
					this.companyPositionId = ''
					this.companyPositionName = ''
					this.companyPositionUserName = ''
					this.companyPositionPhone = ''
				}

				this.dialogFormVisibleKt2 = true
			},
			// 添加banner图
			addNoticeTo() {

				if (this.companyPositionName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入联系岗位',
						type: 'warning'
					});
					return
				}
				if (this.companyPositionUserName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入联系人姓名',
						type: 'warning'
					});
					return
				}
				if (this.companyPositionPhone === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入联系电话',
						type: 'warning'
					});
					return
				}
				var datas = {
					companyPositionId: this.companyPositionId,
					companyPositionName: this.companyPositionName,
					companyPositionUserName: this.companyPositionUserName,
					companyPositionPhone: this.companyPositionPhone
				}
				if (this.indexType == -1) {
					this.companyPeopleList.push(datas)
				} else {
					this.companyPeopleList[this.indexType] = datas
				}
				this.dialogFormVisibleKt2 = false

			},
			// 修改
			amendBanner(rows) {
				this.title = '修改'
				this.roomId = rows.roomId
				this.roomType = rows.roomType
				this.roomName = rows.roomName
				this.roomNo = rows.roomNo
				this.isOpen = rows.isOpen
				this.dialogFormVisibleKt2 = true

			},
			// 状态
			changeKt(row) {
				this.$http({
					url: this.$http.adornUrl('room/updateRoom'),
					method: 'post',
					data: this.$http.adornData({
						'goodsId': row.goodsId,
						'roomId': row.roomId,
						'roomType': row.roomType,
						'roomName': row.roomName,
						'roomNo': row.roomNo,
						'isOpen': row.isOpen,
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
								this.dataSelectKt()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.dataSelectKt()
							}
						})
					}

				})
			},
			//删除空调
			deletes(row) {
				let delid = row.roomId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`room/deleteRoomById?roomId=${delid}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelectKt()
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
			// 其他联系信息 弹框
			qitaBtn(row) {
				this.companyPeopleList = row.companyPeopleList
				this.dialogFormVisibleKt3 = true
			},
			// 审核弹框
			shenhedelete(row) {
				this.datas = row
				this.activityId = row.companyId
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
				
				// if (this.statusSh == 2) {
				// 	if (this.auditContent == '') {
				// 		this.$notify({
				// 			title: '提示',
				// 			duration: 1800,
				// 			message: '请输入审核理由',
				// 			type: 'warning'
				// 		});
				// 		return
				// 	}
				// 	if (this.auditContent.length > 100) {
				// 		this.$notify({
				// 			title: '提示',
				// 			duration: 1800,
				// 			message: '审核理由最多可输入100字',
				// 			type: 'warning'
				// 		});
				// 		return
				// 	}
				// }
			var datasNew = this.datas
			datasNew.status = this.statusSh
				this.$http({
					url: this.$http.adornUrl('company/updateCompany'),
					method: 'post',
					data: this.$http.adornParams(datasNew)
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
			// 获取配置
			xianshi() {
			  // 获取 企业服务类型
			  this.$http({
			    url: this.$http.adornUrl('common/type/1042'),
			    method: 'get',
			    params: this.$http.adornParams({})
			  }).then(({
			    data
			  }) => {
			    if (data.code == 0) {
					if(data.data.value){
						this.qiyeTypeList = data.data.value.split(',')
					}
			      
			    }
			  })
			},
		},
		mounted() {
			this.dataSelect()
			this.xianshi()
		}
	}
</script>

<style scoped="scoped">
.merchant-list-page {
	overflow-x: hidden;
}

.merchant-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.merchant-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.merchant-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.merchant-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.merchant-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.merchant-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.merchant-list-page__filter-input {
	width: 160px;
}

.merchant-list-page__filter-select {
	width: 150px;
}

.merchant-list-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.merchant-list-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.merchant-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.merchant-list-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.merchant-list-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.merchant-list-page__tag {
	color: var(--nf-brand, #ff3530);
}

.merchant-list-page__tag--success {
	color: #13ce66;
}

.merchant-list-page__tag--danger {
	color: #f56c6c;
}

.merchant-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.merchant-list-page >>> .el-table td,
.merchant-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.merchant-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.merchant-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.merchant-list-page >>> .el-input__inner:focus,
.merchant-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

.merchant-list-page >>> .el-button + .el-button {
	margin-left: 0;
	margin-top: 5px;
}

@media (max-width: 768px) {
	.merchant-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.merchant-list-page__filter-item {
		width: 100%;
	}

	.merchant-list-page__filter-input,
	.merchant-list-page__filter-select {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.merchant-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}

	/* .el-button+.el-button {
		margin-left: 0 !important;
		margin-top: 5px !important;
	} */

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

	.text_color span {
		margin-right: 5px;
	}

	.shop_item {
		/* margin-top: 60px; */
		padding-left: 20px;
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