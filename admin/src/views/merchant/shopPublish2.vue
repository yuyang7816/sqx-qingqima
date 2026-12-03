<template>
	<div class="shop-publish2-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">商户管理</span>
			<h1 class="shop-publish2-page__title">
				<span v-if="goodsCategory==1">添加台球桌</span>
				<span v-if="goodsCategory==2">添加棋牌桌</span>
			</h1>
			<p class="shop-publish2-page__desc">填写桌台基础信息、价格配置与开台前后展示图片后发布</p>
		</div>

		<div class="nf-filter-card">
			<div class="shop-publish2-page__filter-header">操作</div>
			<div class="shop-publish2-page__filter-body">
				<div class="shop-publish2-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回列表</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card shop-publish2-page__section-card">
			<div class="shop-publish2-page__section-title">基本信息</div>
			<el-row class="shop-publish2-page__form-row">
				<el-col :span="12" v-if="goodsCategory==1" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">台球桌名称：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入台球桌名称" v-model="title" autosize>
					</el-input>
				</el-col>
				<el-col :span="12" v-if="goodsCategory==2" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">棋牌桌名称：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入棋牌桌名称" v-model="title" autosize>
					</el-input>
				</el-col>
				<el-col :span="12" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">桌台信息：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入桌台信息" type="text" :min="0"
						:controls="false" v-model="goodsType" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">小时价：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入小时价" type="number" :min="0"
						:controls="false" v-model="hourPrice" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">分钟价：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入分钟价" type="number" :min="0"
						:controls="false" v-model="minutePrice" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">押金：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入押金" type="number" :min="0"
						:controls="false" v-model="cashPledge" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">预约价格：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入预约价格" type="number" :min="0"
						:controls="false" v-model="subscription" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">语音播报token：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入语音播报token" v-model="yyToken"
						autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">语音播报ID：</span>
					<el-input class="shop-publish2-page__form-control margin15" placeholder="请输入语音播报ID" v-model="yyId"
						autosize></el-input>
				</el-col>
				<el-col :span="12" v-if="goodsCategory==1" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">台球桌销量：</span>
					<el-input class="shop-publish2-page__form-control margin15" v-model="sales" placeholder="请输入台球桌销量" type="number"
						:controls="false" autosize></el-input>
				</el-col>
				<el-col :span="12" v-if="goodsCategory==2" class="shop-publish2-page__form-item">
					<span class="shop-publish2-page__form-label">棋牌桌销量：</span>
					<el-input class="shop-publish2-page__form-control margin15" v-model="sales" placeholder="请输入棋牌桌销量" type="number"
						:controls="false" autosize></el-input>
				</el-col>
			</el-row>
		</div>

		<div class="nf-table-card shop-publish2-page__section-card">
			<div class="shop-publish2-page__section-title">桌台图片</div>
			<div class="shop-publish2-page__upload-row">
				<span class="shop-publish2-page__form-label shop-publish2-page__form-label--fixed">开台前图片：</span>
				<div class="shop-publish2-page__upload-box">
					<el-upload class="avatar-uploader" v-model="goods_image" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess1">
						<img v-if="goods_image" :src="goods_image" class="avatar shop-publish2-page__cover-img" />
						<i v-else class="el-icon-plus avatar-uploader-icon shop-publish2-page__upload-icon"></i>
					</el-upload>
				</div>
			</div>
			<div class="shop-publish2-page__upload-row">
				<span class="shop-publish2-page__form-label shop-publish2-page__form-label--fixed">开台后图片：</span>
				<div class="shop-publish2-page__upload-box">
					<el-upload class="avatar-uploader" v-model="goodsTitleImage"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess2">
						<img v-if="goodsTitleImage" :src="goodsTitleImage" class="avatar shop-publish2-page__cover-img" />
						<i v-else class="el-icon-plus avatar-uploader-icon shop-publish2-page__upload-icon"></i>
					</el-upload>
				</div>
			</div>
		</div>

		<div class="nf-filter-card shop-publish2-page__footer-card">
			<div class="shop-publish2-page__footer-actions">
				<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回上一页</el-button>
				<el-button size="small" type="primary" icon="el-icon-document" v-loading="tableDataLoading" @click="artiReleass">确认发布
				</el-button>
			</div>
		</div>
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

	// const tinymceCDN =
	//   "https://cdn.jsdelivr.net/npm/tinymce-all-in-one@4.9.3/tinymce.min.js";

	export default {
		name: "Tinymce",
		components: {
			quillEditor,
		},
		data() {
			return {
				sales: '',
				//台球桌套餐id值
				tcitem: [],
				statusmain: [],
				store_lable: [],
				bq: '',
				specif: "",
				title: "",
				merchants: "",
				goods_attr: "",
				goods_price: "",
				door_pwd: "",
				skuImg: "",
				postagePrice: "",
				room_num: "",
				user_time: '',
				package_price: '',
				warm_reminder: "",
				wifi_pwd: "",
				attr: [],
				valueData: [],
				goods_cate_id: [],
				status: "",
				photos: "",
				goods_image: "",
				goodsTitleImage: '',
				id: "",
				height: 435,
				item: [],
				itemq: [],
				// 富文本内容
				content: "",
				quillOptions: quillConfig,
				tableDataLoading: false,
				channels: '',
				goodsCategory: '',
				hourPrice: '',
				minutePrice: '',
				cashPledge: '',
				subscription: '',
				yyToken: '',
				yyId: '',
				goodsType: '',


			};
		},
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
			handleAvatarSuccess1(file, fileList) {
				this.goods_image = file.data;
			},
			handleAvatarSuccess2(file, fileList) {
				this.goodsTitleImage = file.data;
			},

			//上传成功
			handleUploadSuccess(file, fileList) {
				this.photos += file.data + ",";
			},
			// 返回上一级
			prev() {
				// this.$router.back()
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId
				this.$router.push({
					path: '/merchIncome',
					query: {
						storeId: storeId,
						merchantId: merchantId,
						activeName: 'shop'
					}
				});
			},
			//台球馆套餐
			getshoptc() {
				let storeId = this.$route.query.storeId

				this.$http({
					url: this.$http.adornUrl('product/selectProductList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': '',
						'limit': '',
						'productName': '',
						'tearoomId': storeId
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.statusmain = returnData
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
			// 发布台球桌
			artiReleass() {
				// let photost = this.photos;
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId
				// photost = photost.substr(0, photost.length - 1);
				if (this.goodsCategory == 1) {
					if (this.title == "") {
						this.$notify({
							title: "提示",
							duration: 1800,
							message: "请输入台球桌名称",
							type: "warning",
						});
						return;
					}
				}
				if (this.goodsCategory == 2) {
					if (this.title == "") {
						this.$notify({
							title: "提示",
							duration: 1800,
							message: "请输入棋牌桌名称",
							type: "warning",
						});
						return;
					}
				}

				if (this.hourPrice == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入小时价",
						type: "warning",
					});
					return;
				}
				if (this.minutePrice == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入分钟价",
						type: "warning",
					});
					return;
				}
				if (this.cashPledge == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入押金",
						type: "warning",
					});
					return;
				}
				if (this.subscription == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入预约价格",
						type: "warning",
					});
					return;
				}
				if (this.goods_image == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请上传开台前图片",
						type: "warning",
					});
					return;
				}
				if (this.goodsTitleImage == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请上传开台后图片",
						type: "warning",
					});
					return;
				}
				if (this.goodsType == "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入桌台信息",
						type: "warning",
					});
					return;
				}
				let goodsLabel = this.store_lable.toString()
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl("goods/insertGoods"),
					method: "post",
					data: this.$http.adornData({
						'tearoomId': storeId,
						'goodsName': this.title,
						'goodsCoverImage': this.goods_image,
						'goodsDetails': this.content,
						'goodsTitleImage': this.goodsTitleImage,
						'goodsTips': this.warm_reminder,
						'labels': goodsLabel, //标签
						'sales': this.sales,
						'channels': this.channels,
						'goodsCategory': this.goodsCategory,
						'hourPrice': this.hourPrice,
						'minutePrice': this.minutePrice,
						'cashPledge': this.cashPledge,
						'subscription': this.subscription,
						'yyToken': this.yyToken,
						'yyId': this.yyId,
						'goodsType': this.goodsType,



					}),
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.$message({
							message: "操作成功",
							type: "success",
							duration: 1500,
							onClose: () => {
								this.title = "";
								this.type = "";
								this.merchants = "";
								this.goods_price = "";
								this.door_pwd = "";
								this.goods_attr = "";
								this.content = "";
								this.sales = '';
								this.postagePrice = "";
								this.store_type_id = "";
								this.hourPrice = "";
								this.minutePrice = "";
								this.cashPledge = "";
								this.subscription = "";
								this.yyToken = "";
								this.yyId = "";



								this.tableDataLoading = false
								if (this.goodsCategory == 1) {
									this.$router.push({
										path: '/merchIncome',
										query: {
											storeId: storeId,
											merchantId: merchantId,
											activeName: 'shop'
										}
									});
								} else {
									this.$router.push({
										path: '/merchIncome',
										query: {
											storeId: storeId,
											merchantId: merchantId,
											activeName: 'shopQp'
										}
									});
								}

							},
						});
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
							}
						})
					}

				});
			},
			select(item) {
				this.item.push(item)
				var goodsid = []
				this.item.forEach(index => {
					goodsid.push(index.productId)
				})
				var d = goodsid.toLocaleString();
				this.goods_cate_id = d
				console.log(this.goods_cate_id)
			},



		},
		mounted() {
			this.goodsCategory = this.$route.query.goodsCategory
			this.getshoptc()
		},

	};
</script>

<style scoped="scoped">
.shop-publish2-page {
	overflow-x: hidden;
	padding-bottom: 16px;
}

.shop-publish2-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.shop-publish2-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.shop-publish2-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.shop-publish2-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.shop-publish2-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.shop-publish2-page__section-card {
	margin-bottom: 12px;
}

.shop-publish2-page__section-card:last-of-type {
	margin-bottom: 0;
}

.shop-publish2-page__section-title {
	margin-bottom: 12px;
	padding-left: 10px;
	font-size: 15px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
	border-left: 3px solid var(--nf-brand, #ff3530);
}

.shop-publish2-page__form-row {
	margin-bottom: 4px;
}

.shop-publish2-page__form-item {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	margin-bottom: 12px;
	min-width: 0;
}

.shop-publish2-page__form-label {
	flex-shrink: 0;
	width: 120px;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.shop-publish2-page__form-label--fixed {
	width: 100px;
	text-align: right;
}

.shop-publish2-page__form-control {
	flex: 1;
	min-width: 0;
	max-width: 360px;
}

.shop-publish2-page__upload-row {
	display: flex;
	align-items: center;
	margin-bottom: 16px;
	gap: 12px;
}

.shop-publish2-page__upload-box {
	width: 148px;
	height: 148px;
	background-color: #fbfdff;
	border: 1px dashed var(--nf-border, #c0ccda);
	border-radius: 6px;
	text-align: center;
	line-height: 148px;
}

.shop-publish2-page__cover-img {
	width: 140px;
	height: 140px;
}

.shop-publish2-page__upload-icon {
	font-size: 28px;
	color: #8c939d;
}

.shop-publish2-page__footer-card {
	margin-bottom: 0;
}

.shop-publish2-page__footer-actions {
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

.el-table--enable-row-transition .el-table__body td {
	text-align: center;
}

.imgWrap .avatar-uploader .el-upload {
	width: 60px;
}

.el-table .cell {
	text-align: center !important;
}

.el-tag--medium {
	margin-right: 10px;
}

.shop-publish2-page >>> .el-input__inner:focus,
.shop-publish2-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.shop-publish2-page__form-control {
		width: 100%;
		max-width: 100%;
	}
}
</style>
