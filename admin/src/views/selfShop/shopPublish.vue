<template>
	<div class="shop-publish-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">自营商城</span>
			<h1 class="shop-publish-page__title">商品发布</h1>
			<p class="shop-publish-page__desc">填写商品基础信息、规格属性、图片与详情后发布上架</p>
		</div>

		<div class="nf-filter-card">
			<div class="shop-publish-page__filter-header">操作</div>
			<div class="shop-publish-page__filter-body">
				<div class="shop-publish-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回列表</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card shop-publish-page__section-card">
			<div class="shop-publish-page__section-title">基本信息</div>
			<el-row class="shop-publish-page__form-row">
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品标题：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入商品标题" v-model="title" autosize>
					</el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品分类：</span>
					<el-cascader class="shop-publish-page__form-control margin15" v-model="value" :options="typeDatas" placeholder="请选择商品分类"
						:show-all-levels="false" :change-on-select="true"
						:props="{ expandTrigger: 'hover', label: 'name', value: 'id' }" @change="handleChange1">
					</el-cascader>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品原价：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入商品原价" type="number" :min="0"
						:controls="false" v-model="originalPrice" autosize></el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品价格：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入商品价格" type="number" :min="0"
						:controls="false" v-model="price" autosize></el-input>
				</el-col>
			</el-row>
			<el-row class="shop-publish-page__form-row">
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">会员价格：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入会员价格" type="number" :min="0"
						:controls="false" v-model="memberPrice" autosize></el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品佣金：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="例0.1 等于10%" type="number" :min="0"
						:controls="false" v-model="commissionPrice" autosize></el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品积分：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入商品积分" type="number" :min="0"
						:controls="false" v-model="integral" autosize></el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品销量：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入商品销量" type="number" :min="0"
						:controls="false" v-model="sales" autosize></el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品状态：</span>
					<el-select v-model="status" class="shop-publish-page__form-control margin15" placeholder="请选择商品状态">
						<el-option v-for="(item, index) in statusmain2" :key="index" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">必买理由：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入必买理由" v-model="buyReason" autosize>
					</el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">是否发货：</span>
					<el-select v-model="isExpress" class="shop-publish-page__form-control margin15" placeholder="请选择商品是否发货">
						<el-option v-for="(item, index) in isExpressmain" :key="index" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品品牌：</span>
					<el-select v-model="brandId" class="shop-publish-page__form-control margin15" placeholder="请选择商品品牌">
						<el-option v-for="(item, index) in brandIds" :key="index" :label="item.name" :value="item.id">
						</el-option>
					</el-select>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">商品产地：</span>
					<el-input class="shop-publish-page__form-control margin15" placeholder="请输入商品产地" v-model="chandi" autosize>
					</el-input>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">导航归属：</span>
					<el-select v-model="nav_id" class="shop-publish-page__form-control margin15" placeholder="请选择导航归属">
						<el-option v-for="(item, index) in navList" :key="index" :label="item.name" :value="item.id">
						</el-option>
					</el-select>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">精选好物：</span>
					<el-radio-group v-model="isSelect">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="0">否</el-radio>
					</el-radio-group>
				</el-col>
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">首页商品：</span>
					<el-radio-group v-model="homeGoods">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="0">否</el-radio>
					</el-radio-group>
				</el-col>
			</el-row>
			<el-row class="shop-publish-page__form-row">
				<el-col :span="6" class="shop-publish-page__form-item">
					<span class="shop-publish-page__form-label">每日推荐：</span>
					<el-radio-group v-model="isRecommend">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="0">否</el-radio>
					</el-radio-group>
				</el-col>
			</el-row>
			<el-row class="shop-publish-page__form-row">
				<el-col :span="24" class="shop-publish-page__form-item shop-publish-page__form-item--full">
					<span class="shop-publish-page__form-label">商品主题：</span>
					<el-checkbox-group v-model="themeId" class="margin15">
						<el-checkbox v-for="(item,index) in themeList" :key="index" :label="item.id">{{item.name}}
						</el-checkbox>
					</el-checkbox-group>
				</el-col>
			</el-row>
		</div>

		<div class="nf-table-card shop-publish-page__section-card">
			<div class="shop-publish-page__section-title">商品图片</div>
			<div class="shop-publish-page__upload-row">
				<span class="shop-publish-page__form-label shop-publish-page__form-label--fixed">商品封面图：</span>
				<div class="shop-publish-page__upload-box">
					<el-upload class="avatar-uploader" v-model="coverImg"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess1">
						<img v-if="coverImg" :src="coverImg" class="avatar shop-publish-page__cover-img" />
						<i v-else class="el-icon-plus avatar-uploader-icon shop-publish-page__upload-icon"></i>
					</el-upload>
				</div>
			</div>
			<div class="shop-publish-page__upload-row shop-publish-page__upload-row--wrap">
				<span class="shop-publish-page__form-label shop-publish-page__form-label--fixed">商品轮播图：</span>
				<div class="shop-publish-page__carousel-list">
					<el-upload :action="$http.adornUrlUp('alioss/upload')" list-type="picture-card"
						:on-success="handleUploadSuccess" :on-change="handleChange" :on-remove="handleRemove">
						<i class="el-icon-plus"></i>
					</el-upload>
				</div>
			</div>
		</div>

		<div class="nf-table-card shop-publish-page__section-card">
			<div class="shop-publish-page__section-title">商品规格</div>
			<div class="shop-publish-page__spec-row">
				<span class="shop-publish-page__form-label shop-publish-page__form-label--fixed">商品规格：</span>
				<el-radio-group v-model="guige" @change="guigeChange">
					<el-radio :label="1">单规格</el-radio>
					<el-radio :label="2">多规格</el-radio>
				</el-radio-group>
				<div v-if="guigeshow" class="shop-publish-page__spec-select">
					<el-select v-model="ruleId" placeholder="请选择商品规格" class="shop-publish-page__form-control"
						@change="selectTrigger(ruleId)">
						<el-option v-for="(item, index) in specifdata" :key="index" :label="item.rule_name"
							:value="item.id">
						</el-option>
					</el-select>
				</div>
			</div>
			<div v-if="ruleValue" class="shop-publish-page__rule-block">
				<div class="ruleitem" v-for="(item, index) in ruleValue" :key="index">
					<div>
						{{ item.rule_value }}
						<span @click="deleterule(index)">
							<icon-svg name="schu" class="ruleicon"></icon-svg>
						</span>
					</div>
					<div>
						<el-tag :key="tag" v-for="(tag, j) in item.attribute.split(',')" closable
							:disable-transitions="false" @close="handleClose(tag, j, item)">
							{{ tag }}
						</el-tag>
						<el-input class="input-new-tag" v-model="inputValues[index]" ref="saveTagInput" size="small"
							style="width: 120px" placeholder="请输入属性名"
							@keyup.enter.native="handleInputConfirm(index, item)">
						</el-input>
						<el-button class="button-new-tag" size="small" @click="handleInputConfirm(index, item)">添加
						</el-button>
					</div>
				</div>
				<div class="shop-publish-page__spec-actions" v-if="ruleshow">
					<div v-if="isshow" class="btn_specif">
						<el-button size="small" type="primary" @click="btnToclick()">添加新规格</el-button>
						<el-button size="small" type="success" @click="create()">立即生成</el-button>
					</div>
				</div>
				<div class="shop-publish-page__spec-inline">
					<div v-if="!isshow" class="shop-publish-page__spec-form">
						<div class="shop-publish-page__spec-field">
							<span class="shop-publish-page__form-label shop-publish-page__form-label--inline">规格：</span>
							<el-input class="shop-publish-page__spec-input" v-model="releobject.value" placeholder="例:颜色"></el-input>
						</div>
						<div class="shop-publish-page__spec-field">
							<span class="shop-publish-page__form-label shop-publish-page__form-label--inline">规格值：</span>
							<el-input class="shop-publish-page__spec-input" v-model="releobject.detail" placeholder="例:黑色"></el-input>
						</div>
						<div class="shop-publish-page__spec-field shop-publish-page__spec-field--actions">
							<el-button size="small" type="primary" @click="speciTo()">确 定</el-button>
							<el-button size="small" @click="speciTotwo()">取 消</el-button>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div v-if="propshow" class="nf-table-card shop-publish-page__section-card">
			<div class="shop-publish-page__section-title">商品属性</div>
			<div class="shop-publish-page__attr-wrap">
				<div class="property_table">
					<table style="width: 100%">
						<tr style="display: flex">
							<th style="width: 120px; text-align: left" v-for="(item, index) in headerData" :key="index">
								{{ item }}
							</th>
						</tr>
					</table>
					<el-table :data="valueData">
						<el-table-column v-if="detailJson.length == 1" prop="value[0]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 2" prop="value[0]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 2" prop="value[1]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 3" prop="value[0]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 3" prop="value[2]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 3" prop="value[1]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 4" prop="value[0]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 4" prop="value[2]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 4" prop="value[3]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 4" prop="value[1]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 5" prop="value[0]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 5" prop="value[2]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 5" prop="value[4]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 5" prop="value[3]" width="120">
						</el-table-column>
						<el-table-column v-if="detailJson.length == 5" prop="value[1]" width="120">
						</el-table-column>
						<el-table-column prop="skuImg" width="100">
							<template slot-scope="scope">
								<div class="imgWrap shop-publish-page__sku-upload">
									<el-upload style="width: 60px; height: 60px" class="avatar-uploader"
										v-model="scope.row.skuImg"
										:action="$http.adornUrlUp('alioss/upload')"
										:show-file-list="false" :on-success="handleAvatarSuccess">
										<img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="avatar shop-publish-page__sku-img" />
										<i v-else class="el-icon-plus avatar-uploader-icon"
											@click="curRowIndex = scope.$index"></i>
									</el-upload>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="skuOriginalPrice" width="120">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.skuOriginalPrice"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="skuPrice" width="120">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.skuPrice"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="memberPrice" width="120">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.memberPrice"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="stock" width="120">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.stock"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="sales" width="120">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.sales"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column width="120">
							<template slot-scope="scope">
								<el-button :disabled="!isAuth('userList:delete')" size="mini" type="danger"
									@click="deleter(scope.$index)">删除
								</el-button>
							</template>
						</el-table-column>
					</el-table>
				</div>
			</div>
		</div>

		<div v-if="propshow1" class="nf-table-card shop-publish-page__section-card">
			<div class="shop-publish-page__section-title">商品属性</div>
			<div class="shop-publish-page__attr-wrap shop-publish-page__attr-wrap--single">
				<div class="property_table">
					<table style="width: 100%">
						<tr style="display: flex">
							<th style="width: 150px; text-align: left" v-for="(item, index) in headerData2"
								:key="index">
								{{ item }}
							</th>
						</tr>
					</table>
					<el-table :data="valueData2">
						<el-table-column prop="skuImg" width="150">
							<template slot-scope="scope">
								<div class="imgWrap shop-publish-page__sku-upload">
									<el-upload style="width: 60px; height: 60px" class="avatar-uploader"
										v-model="scope.row.skuImg"
										:action="$http.adornUrlUp('alioss/upload')"
										:show-file-list="false" :on-success="handleAvatarSuccess3">
										<img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="avatar shop-publish-page__sku-img" />
										<i v-else class="el-icon-plus avatar-uploader-icon"
											@click="curRowIndex = scope.$index"></i>
									</el-upload>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="skuOriginalPrice" width="150">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.skuOriginalPrice"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="skuPrice" width="150">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.skuPrice"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="memberPrice" width="150">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.memberPrice"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="stock" width="150">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.stock"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="sales" width="150">
							<template slot-scope="scope">
								<div>
									<el-input type="text" v-model="scope.row.sales"
										style="width: 80px; font-size: 14px">
									</el-input>
								</div>
							</template>
						</el-table-column>
					</el-table>
				</div>
			</div>
		</div>

		<div class="nf-table-card shop-publish-page__section-card">
			<div class="shop-publish-page__section-title">物流设置</div>
			<div class="shop-publish-page__postage-row">
				<span class="shop-publish-page__form-label">是否包邮：</span>
				<el-radio-group v-model="positage" @change="agreeChange">
					<el-radio :label="1">是</el-radio>
					<el-radio :label="0">否</el-radio>
					<el-input v-if="priceshow" class="shop-publish-page__postage-input" placeholder="请输入邮费" type="number"
						v-model="postagePrice" autosize></el-input>
				</el-radio-group>
			</div>
		</div>

		<div class="nf-table-card shop-publish-page__section-card">
			<div class="shop-publish-page__section-title">商品详情</div>
			<div class="tinymce-content shop-publish-page__editor-wrap">
				<quill-editor ref="myTextEditor" v-model="descrition" :options="quillOptions" class="shop-publish-page__editor">
				</quill-editor>
			</div>
		</div>

		<div class="nf-filter-card shop-publish-page__footer-card">
			<div class="shop-publish-page__footer-actions">
				<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回上一页</el-button>
				<el-button size="small" type="primary" icon="el-icon-document" @click="artiReleass">发布商品</el-button>
			</div>
		</div>
	</div>
</template>

<script>
	import {
		quillEditor
	} from "vue-quill-editor";
	import "quill/dist/quill.core.css";
	import "quill/dist/quill.snow.css";
	import "quill/dist/quill.bubble.css";
	import quillConfig from "./quill-config.js";

	// const tinymceCDN =
	//   "https://cdn.jsdelivr.net/npm/tinymce-all-in-one@4.9.3/tinymce.min.js";

	export default {
		name: "Tinymce",
		components: {
			quillEditor,
		},
		data() {
			return {
				specif: "",
				typeId: "",
				title: "",
				merchants: "",
				originalPrice: "",
				price: "",
				memberPrice: "",
				positage: 1,
				guige: 2,
				skuImg: "",
				ruleId: "",
				postagePrice: "",
				priceshow: false,
				isshow: true,
				commissionPrice: "",
				integral: "",
				buyReason: "",
				chandi:'',
				nav_id:'',
				ruleshow: false,
				propshow: false,
				guigeshow: true,
				propshow1: false,
				ruleValue: [],
				attr: [],
				attrs: [],
				headerData: [],
				valueData: [],
				detailJson: [],
				inputValues: {
					inputValue0: "",
					inputValue1: "",
					inputValue2: "",
					inputValue3: "",
					inputValue4: "",
					inputValue5: "",
				},
				sku: [],
				img: "",
				sales: "",
				status: "",
				photos: "",
				typeDatas: [],
				value: [],
				isSelect: 1,
				homeGoods: 1,
				isRecommend: 1,
				isExpress: "",
				coverImg: "",
				valueData2: [],
				headerData2: [],
				statusmain2: [{
						value: 1,
						label: "上架",
					},
					{
						value: 2,
						label: "下架",
					},
				],
				isExpressmain: [{
						value: 1,
						label: "普通商品需要发货",
					},
					{
						value: 2,
						label: "虚拟商品无需发货",
					},
					{
						value: 3,
						label: "门店核销无需发货",
					},
				],
				attrName: "",
				ruleName: "",
				attrValue: [],
				releobject: {
					value: "",
					detail: "",
				},
				brandId: "",
				brandIds: [],
				navList:[],
				themeId: [],
				themeList: [],
				specifdata: [],
				dialogVisible: false,
				isShow: false,
				hideUpload: false,
				limit: 1,
				id: "",
				hasChange: false,
				hasInit: false,
				tinymceId: "tinymceId",
				height: 435,
				toolbar: [],
				menubar: "file edit insert view format table",
				languageTypeList: {
					en: "en",
					zh: "zh_CN",
				},
				artiCletypes: [],
				// 富文本内容
				descrition: "",
				quillOptions: quillConfig,
			};
		},
		// watch: {
		//     descrition(val) {
		//         if (!this.hasChange && this.hasInit) {
		//             this.$nextTick(() => window.tinymce.get(this.tinymceId).setContent(val || ''))
		//         }
		//     }
		// },
		methods: {
			// 图标上传
			handleAvatarSuccess(file) {
				if (this.curRowIndex == 0) {
					this.skuImg = file.data;
					this.valueData[0].skuImg = this.skuImg;
					return;
				} else {
					this.skuImg = file.data;
					this.valueData[this.curRowIndex].skuImg = this.skuImg;
				}
			},
			// 图标上传
			handleAvatarSuccess3(file) {
				this.skuImg = file.data;
				this.valueData2[0].skuImg = this.skuImg;
			},
			// 是否包邮
			agreeChange(val) {
				if (val == 1) {
					this.priceshow = true;
					this.postagePrice = "";
				} else {
					this.priceshow = false;
					this.postagePrice = 0;
				}
			},
			// 是否多规格
			guigeChange(val) {
				if (val == 2) {
					this.ruleId = "";
					this.guigeshow = true;
					this.propshow1 = false;
				} else {
					this.ruleId = 0;
					this.guigeshow = false;
					this.propshow1 = true;
					this.propshow = false;
					this.ruleshow = false;
					this.attr = [];
					this.ruleValue = [];
					this.guigeclect();
				}
			},
			// 单规格
			guigeclect() {
				if (this.originalPrice == "") {
					this.originalPrice = "0";
				}
				if (this.price == "") {
					this.price = "0";
				}
				if (this.memberPrice == "") {
					this.memberPrice = "0";
				}
				this.$http({
					url: this.$http.adornUrl2("/admin/goods/danguige"),
					method: "get",
					params: this.$http.adornParams({
						originalPrice: this.originalPrice,
						price: this.price,
						memberPrice: this.memberPrice,
						coverImg: this.coverImg,
					}),
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.headerData2 = returnData.header;
					this.valueData2 = returnData.value;
					this.propshow = false;
					this.propshow1 = true;
					this.sku = returnData.value;
				});
			},
			handleChange1(value) {
				this.value.forEach((element) => {
					this.typeId = element;
				});
			},
			handleChange(file, fileList) {
				this.hideUpload = fileList.length >= this.limit;
			},
			handleRemove(file, fileList) {
				this.hideUpload = fileList.length >= this.limit;
			},
			handleAvatarSuccess1(file, fileList) {
				this.coverImg = file.data;
			},
			//上传成功
			handleUploadSuccess(file, fileList) {
				this.photos += file.data + ",";
			},
			// 返回上一级
			prev() {
				this.$router.back();
			},
			// 发布商品
			artiReleass() {
				let photost = this.photos;
				photost = photost.substr(0, photost.length - 1);
				if (this.title == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入商品标题",
						type: "warning",
					});
					return;
				}
				if (this.typeId == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请选择商品类型",
						type: "warning",
					});
					return;
				}
				if (this.originalPrice == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入商品原价",
						type: "warning",
					});
					return;
				}
				if (this.originalPrice < 1) {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "商品原价不能小于1元",
						type: "warning",
					});
					return;
				}
				if (this.price == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入商品价格",
						type: "warning",
					});
					return;
				}
				if (this.price < 1) {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "商品价格不能小于1元",
						type: "warning",
					});
					return;
				}
				if (this.memberPrice == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入会员价格",
						type: "warning",
					});
					return;
				}
				if (this.status == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请选择商品状态",
						type: "warning",
					});
					return;
				}
				if (this.sales == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入商品销量",
						type: "warning",
					});
					return;
				}
				// if (this.commissionPrice == '') {
				//     this.$notify({
				//         title: '提示',
				//         duration: 1800,
				//         message: '请输入商品佣金',
				//         type: 'warning'
				//     });
				//     return
				// }
				if (this.integral == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入商品积分",
						type: "warning",
					});
					return;
				}
				if (this.buyReason == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入必买理由",
						type: "warning",
					});
					return;
				}
				if (this.isExpress == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请选择商品是否发货",
						type: "warning",
					});
					return;
				}
				if (this.chandi == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入商品产地",
						type: "warning",
					});
					return;
				}
				if (this.nav_id == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请选择导航归属",
						type: "warning",
					});
					return;
				}
				
				if (this.coverImg == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请选择商品封面图",
						type: "warning",
					});
					return;
				}
				if (this.descrition == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入商品详情",
						type: "warning",
					});
					return;
				}
				if (this.sku.length == 0) {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请选择商品规格",
						type: "warning",
					});
					return;
				}
				if (this.positage == 0) {
					if (this.postagePrice === "") {
						this.$notify({
							title: "提示",
							duration: 1800,
							message: "请输入邮费",
							type: "warning",
						});
						return;
					}
				}

				this.$http({
					url: this.$http.adornUrl2("/admin/goods/add_goods"),
					method: "post",
					data: this.$http.adornData({
						goods_images: photost,
						title: this.title,
						cate_id: this.typeId,
						old_price: this.originalPrice,
						new_price: this.price,
						vip_price: this.memberPrice,
						goods_sales: this.sales,
						status: this.status,
						goods_image: this.coverImg,
						descrition: this.descrition,
						com_price: this.commissionPrice,
						goods_jifen: this.integral,
						is_jingxuan: this.isSelect,
						is_index: this.homeGoods,
						buy_reason: this.buyReason,
						chandi:this.chandi,
						nav_id:this.nav_id,
						is_tuijian: this.isRecommend,
						is_fahuo: this.isExpress,
						express_price: this.postagePrice,
						goods_sku: this.sku,
						attr: this.attr,
						pinpai_id: this.brandId,
						is_baoyou: this.positage,
						is_guige: this.guige,
						guige_id: this.ruleId,
						theme_id: this.themeId.toString()
					}),
				}).then(({
					data
				}) => {
					this.$message({
						message: "操作成功",
						type: "success",
						duration: 1500,
						onClose: () => {
							this.title = "";
							this.type = "";
							this.merchants = "";
							this.price = "";
							this.memberPrice = "";
							this.originalPrice = "";
							this.sales = "";
							this.descrition = "";
							this.postagePrice = "";
							this.status = "";
							this.buyReason = "";
							this.chandi = ''
							this.nav_id = ''
							this.brandId = "";
							this.$router.push({
								path: "/shopAdmin"
							});
						},
					});
				});
			},
			// init() {
			// load(tinymceCDN, (err) => {
			//     if (err) {
			//         this.$message.error(err.message)
			//         return
			//     }
			//     this.initTinymce()
			// })
			// },

			// initTinymce() {
			//     const _this = this
			//     window.tinymce.init({
			//         selector: `#${this.tinymceId}`,
			//         images_upload_handler: function (blobInfo, success, failure) {
			// 			console.log(blobInfo,23111323123);
			//             var xhr, formData;

			//             xhr = new XMLHttpRequest();
			//             xhr.withCredentials = false;
			//             xhr.open('POST', this.$http.adornUrlUp('alioss/upload'));
			//             xhr.onload = function () {
			//                 var json;

			//                 if (xhr.status != 200) {
			//                     failure('HTTP Error: ' + xhr.status);
			//                     return;
			//                 }
			//                 json =JSON.parse(xhr.responseText);
			//                 if (json == "" || json == null) {
			//                     failure('Invalid JSON: ' + xhr.responseText);
			//                     return;
			//                 }
			//                 success(json.data);
			//             };
			//             formData = new FormData();
			//             formData.append('file', blobInfo.blob(), blobInfo.filename());
			//             xhr.send(formData);
			//         },
			//         language: this.languageTypeList['zh'],
			//         height: this.height,
			//         body_class: 'panel-body ',
			//         object_resizing: false,
			//         toolbar: this.toolbar.length > 0 ? this.toolbar : toolbar,
			//         plugins,
			//         menubar: this.menubar,
			//         end_container_on_empty_block: true,
			//         powerpaste_word_import: 'clean',
			//         code_dialog_height: 450,
			//         code_dialog_width: 1000,
			//         advlist_bullet_styles: 'square',
			//         advlist_number_styles: 'default',
			//         imagetools_cors_hosts: ['www.tinymce.com', 'codepen.io'],
			//         default_link_target: '_blank',
			//         link_title: false,
			//         // Image
			//         imagetools_toolbar: 'rotateleft rotateright | flipv fliph | editimage imageoptions',
			//         nonbreaking_force_tab: true, // inserting nonbreaking space &nbsp; need Nonbreaking Space Plugin
			//         init_instance_callback: editor => {
			//             if (_this.descrition) {
			//                 editor.setContent(_this.descrition)
			//             }
			//             _this.hasInit = true
			//             editor.on('NodeChange Change KeyUp SetContent', () => {
			//                 this.hasChange = true
			//                 this.descrition = editor.getContent()
			//             })
			//         },
			//         setup(editor) {
			//             editor.on('FullscreenStateChanged', (e) => {
			//                 _this.fullscreen = e.state
			//             })
			//         }
			//     })
			// },
			// destroyTinymce() {
			//     const tinymce = window.tinymce.get(this.tinymceId)
			//     if (this.fullscreen) {
			//         tinymce.execCommand('mceFullScreen')
			//     }
			//     if (tinymce) {
			//         tinymce.destroy()
			//     }
			// },
			// 商品分类
			dataSelect() {
				this.tableDataLoading = true;
				this.$http({
					url: this.$http.adornUrl2("/admin/goods/goods_cate"),
					method: "get",
					params: this.$http.adornParams({}),
				}).then(({
					data
				}) => {
					this.tableDataLoading = false;
					let returnData = data.data;
					this.typeDatas = returnData;
				});
			},
			// 商品规格
			specifSelect() {
				this.$http({
					url: this.$http.adornUrl2("/admin/goods/guige_list"),
					method: "get",
					params: this.$http.adornParams({}),
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.specifdata = returnData;
				});
			},
			// 删除商品属性
			deleter(index) {
				let length = this.sku.length;
				if (length == 1) {
					this.$message({
						title: "提示",
						type: "error",
						duration: 1800,
						message: "属性至少要有一个",
						type: "warning",
					});
					return;
				} else {
					this.sku.splice(index, 1);
				}
			},
			// 查询商品规格
			selectTrigger(val) {
				this.$http({
					url: this.$http.adornUrl2("/admin/goods/guige_list"),
					method: "get",
					params: this.$http.adornParams({
						rule_id: val,
					}),
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.ruleValue = returnData.rule_value;
					this.attrName = returnData.rule_name;
					this.ruleshow = true;
					this.ruleId = returnData.id;
					this.create();
				});
			},
			deleterule(index) {
				this.ruleValue.splice(index, 1);
			},
			btnToclick() {
				this.isshow = false;
				this.releobject.value = "";
				this.releobject.detail = "";
			},
			speciTotwo() {
				this.isshow = true;
				this.releobject.value = "";
				this.releobject.detail = "";
			},
			speciTo() {
				if (this.releobject.value == "") {
					this.$message({
						title: "提示",
						type: "error",
						duration: 1800,
						message: "请输入规格",
						type: "warning",
					});
					return;
				}
				if (this.releobject.detail == "") {
					this.$message({
						title: "提示",
						duration: 1800,
						type: "error",
						message: "请输入规格值",
						type: "warning",
					});
					return;
				}
				this.ruleValue.push({
					rule_value: this.releobject.value,
					attribute: this.releobject.detail,
				});
				this.isshow = true;
				this.releobject.value = "";
				this.releobject.detail = "";
			},
			handleClose(tag, j, item) {
				var detailarr = item.attribute.split(",");
				detailarr.splice(detailarr.indexOf("tag"), 1);
				if (detailarr.length < 1) {
					this.$message({
						title: "提示",
						type: "error",
						duration: 1800,
						message: "规格值至少要有一个",
						type: "warning",
					});
					return;
				} else {
					item.attribute = String(detailarr);
				}
			},
			handleInputConfirm(index, item) {
				let inputValue = this.inputValues[index];
				if (inputValue) {
					var detailarr = item.attribute.split(",");
					detailarr.push(inputValue);
					for (var i = 0; i < detailarr.length; i++) {
						for (var j = 0; j < detailarr.length; j++) {
							if (detailarr[i] == detailarr[j] && i != j) {
								detailarr.splice(j, 1);
							}
						}
					}
					item.attribute = String(detailarr);
					this.inputValues[index] = "";
				}
				this.inputVisible = false;
			},
			// 获取品牌
			brandSelect() {
				this.tableDataLoading = true;
				this.$http({
					url: this.$http.adornUrl2("/admin/goods/goods_brand"),
					method: "post",
					params: this.$http.adornParams({}),
				}).then(({
					data
				}) => {
					this.tableDataLoading = false;
					let returnData = data.data;
					this.brandIds = returnData;
				});
			},
			// 获取导航归属
			navSelect(){
				this.$http({
					url: this.$http.adornUrl2("/admin/goods/nav_list"),
					method: "post",
					params: this.$http.adornParams({}),
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.navList = returnData;
				});
			},
			//获取主题
			selectThemeList() {
				this.tableDataLoading = true;
				this.$http({
					url: this.$http.adornUrl2("/admin/goods/goods_theme"),
					method: "post",
					params: this.$http.adornParams({}),
				}).then(({
					data
				}) => {
					this.tableDataLoading = false;
					let returnData = data.data;
					this.themeList = returnData;
				});
			},
			// 立即生成
			create() {
				this.attr = [];
				this.attr.push({
					attrName: this.attrName,
					attrValue: this.ruleValue,
					ruleId: this.ruleId,
				});
				if (this.originalPrice == "") {
					this.originalPrice = "0";
				}
				if (this.price == "") {
					this.price = "0";
				}
				if (this.memberPrice == "") {
					this.memberPrice = "0";
				}
				this.$http({
					url: this.$http.adornUrl2(
						`/admin/goods/duoguige?coverImg=${this.coverImg}&originalPrice=${this.originalPrice}&price=${this.price}&memberPrice=${this.memberPrice}`
					),
					method: "post",
					data: this.attr[0],
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.headerData = returnData.header;
					// returnData.value.forEach(res=>{

					// 	for(let i =0;i<res.value.length;i++){
					// 		let s = value+[i]
					// 		res.s= res.value[i]
					// 	}
					// })
					// console.log(returnData.value);
					this.valueData = returnData.value;
					this.propshow = true;
					this.propshow1 = false;
					this.sku = returnData.value;
					this.detailJson = returnData.value[0].detailJson.split(",");
				});
			},

		},
		mounted() {
			// this.init()
			this.dataSelect();
			this.specifSelect();
			this.brandSelect();
			this.selectThemeList();
			this.navSelect()
		},
		// beforeDestroy() {
		//     this.destroyTinymce()
		// },
		// activated() {
		//     if (window.tinymce) {
		//         this.initTinymce()
		//     }
		// },
		// deactivated() {
		//     this.destroyTinymce()
		// }
	};
</script>

<style scoped="scoped">
.shop-publish-page {
	overflow-x: hidden;
	padding-bottom: 16px;
}

.shop-publish-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.shop-publish-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.shop-publish-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.shop-publish-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.shop-publish-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.shop-publish-page__section-card {
	margin-bottom: 12px;
}

.shop-publish-page__section-card:last-of-type {
	margin-bottom: 0;
}

.shop-publish-page__section-title {
	margin-bottom: 12px;
	padding-left: 10px;
	font-size: 15px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
	border-left: 3px solid var(--nf-brand, #ff3530);
}

.shop-publish-page__form-row {
	margin-bottom: 4px;
}

.shop-publish-page__form-item {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	margin-bottom: 12px;
	min-width: 0;
}

.shop-publish-page__form-item--full {
	align-items: flex-start;
}

.shop-publish-page__form-label {
	flex-shrink: 0;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.shop-publish-page__form-label--fixed {
	width: 100px;
	text-align: right;
}

.shop-publish-page__form-label--inline {
	width: 80px;
	text-align: right;
	display: inline-block;
}

.shop-publish-page__form-control {
	width: 200px;
}

.shop-publish-page__upload-row {
	display: flex;
	align-items: center;
	margin-bottom: 16px;
	gap: 12px;
}

.shop-publish-page__upload-row--wrap {
	align-items: flex-start;
	flex-wrap: wrap;
}

.shop-publish-page__upload-box {
	width: 148px;
	height: 148px;
	background-color: #fbfdff;
	border: 1px dashed var(--nf-border, #c0ccda);
	border-radius: 6px;
	text-align: center;
	line-height: 148px;
}

.shop-publish-page__cover-img {
	width: 140px;
	height: 140px;
}

.shop-publish-page__upload-icon {
	font-size: 28px;
	color: #8c939d;
}

.shop-publish-page__carousel-list {
	display: flex;
	flex-wrap: wrap;
	align-items: flex-start;
	gap: 8px;
	flex: 1;
	min-width: 0;
}

.shop-publish-page__spec-row {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 12px;
	margin-bottom: 12px;
}

.shop-publish-page__spec-select {
	margin-left: 8px;
}

.shop-publish-page__rule-block {
	padding-left: 12px;
}

.shop-publish-page__spec-actions {
	margin-top: 16px;
}

.shop-publish-page__spec-inline {
	margin-top: 12px;
}

.shop-publish-page__spec-form {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.shop-publish-page__spec-field {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.shop-publish-page__spec-field--actions {
	gap: 8px;
}

.shop-publish-page__spec-input {
	width: 200px;
}

.shop-publish-page__attr-wrap {
	display: flex;
	flex-direction: column;
	min-width: 0;
	overflow-x: auto;
}

.shop-publish-page__attr-wrap--single .property_table {
	width: 100%;
}

.shop-publish-page__sku-upload {
	width: 60px;
	height: 60px;
	background-color: #fbfdff;
	border: 1px dashed var(--nf-border, #c0ccda);
	border-radius: 6px;
	text-align: center;
	line-height: 60px;
}

.shop-publish-page__sku-img {
	border-radius: 6px;
	width: 60px;
	height: 60px;
}

.shop-publish-page__postage-row {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 12px;
	min-height: 38px;
}

.shop-publish-page__postage-input {
	width: 200px;
	margin-left: 10px;
}

.shop-publish-page__editor-wrap {
	display: flex;
	flex-direction: column;
	min-width: 0;
}

.shop-publish-page__editor {
	padding-bottom: 50px;
	height: 300px;
	width: 100%;
	max-width: 100%;
	display: inline-table;
	margin-bottom: 16px;
}

.shop-publish-page__footer-card {
	margin-bottom: 0;
}

.shop-publish-page__footer-actions {
	display: flex;
	justify-content: center;
	align-items: center;
	gap: 16px;
	flex-wrap: wrap;
}

.margin15 {
	margin-right: 15px;
	margin-top: 0;
	display: inline-block;
}

.tinymce-container {
	position: relative;
	line-height: normal;
}

.tinymce-container>>>.mce-fullscreen {
	z-index: 10000;
}

.tinymce-textarea {
	visibility: hidden;
	z-index: -1;
}

.hide .el-upload--picture-card {
	display: none;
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

.el-tag--medium {
	margin-right: 10px;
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

.property_table {
	flex: 1;
	min-width: 0;
}

.imgWrap .avatar-uploader .el-upload {
	width: 60px;
}

.shop-publish-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.shop-publish-page >>> .el-table td,
.shop-publish-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.shop-publish-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.shop-publish-page >>> .el-table--enable-row-transition .el-table__body td {
	text-align: center;
}

.shop-publish-page >>> .el-table .cell {
	text-align: center !important;
}

.shop-publish-page >>> .el-input__inner:focus,
.shop-publish-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

.shop-publish-page >>> .el-radio__input.is-checked .el-radio__inner {
	border-color: var(--nf-brand, #ff3530);
	background: var(--nf-brand, #ff3530);
}

.shop-publish-page >>> .el-radio__input.is-checked + .el-radio__label {
	color: var(--nf-brand, #ff3530);
}

.shop-publish-page >>> .el-checkbox__input.is-checked .el-checkbox__inner {
	border-color: var(--nf-brand, #ff3530);
	background: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.shop-publish-page__form-control {
		width: 100%;
		max-width: 200px;
	}

	.shop-publish-page__editor {
		height: 260px;
	}
}
</style>
