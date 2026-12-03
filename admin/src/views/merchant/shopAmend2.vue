<template>
	<div class="shop-amend2-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">商户管理</span>
			<h1 class="shop-amend2-page__title">
				<span v-if="goodsCategory==1">台球桌修改</span>
				<span v-if="goodsCategory==2">棋牌桌修改</span>
			</h1>
			<p class="shop-amend2-page__desc">编辑桌台基础信息、价格配置与开台前后展示图片</p>
		</div>

		<div class="nf-filter-card">
			<div class="shop-amend2-page__filter-header">操作</div>
			<div class="shop-amend2-page__filter-body">
				<div class="shop-amend2-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回列表</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card shop-amend2-page__section-card">
			<div class="shop-amend2-page__section-title">基本信息</div>
			<el-row class="shop-amend2-page__form-row">
				<el-col :span="12" v-if="goodsCategory==1" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">台球桌名称：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入台球桌名称" v-model="title" autosize>
					</el-input>
				</el-col>
				<el-col :span="12" v-if="goodsCategory==2" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">棋牌桌名称：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入棋牌桌名称" v-model="title" autosize>
					</el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">桌台信息：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入桌台信息" type="text"
						:controls="false" v-model="goodsType" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">小时价：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入小时价" type="number" :min="0"
						:controls="false" v-model="hourPrice" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">分钟价：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入分钟价" type="number" :min="0"
						:controls="false" v-model="minutePrice" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">押金：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入押金" type="number" :min="0"
						:controls="false" v-model="cashPledge" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">预约价格：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入预约价格" type="number" :min="0"
						:controls="false" v-model="subscription" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">语音播报token：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入语音播报token"
						v-model="yyToken" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">语音播报ID：</span>
					<el-input class="shop-amend2-page__form-control margin15" placeholder="请输入语音播报ID"
						v-model="yyId" autosize></el-input>
				</el-col>
				<el-col :span="12" v-if="goodsCategory==1" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">台球桌销量：</span>
					<el-input class="shop-amend2-page__form-control margin15" v-model="sales" placeholder="请输入台球桌销量" type="number"
						:controls="false" autosize></el-input>
				</el-col>
				<el-col :span="12" v-if="goodsCategory==2" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">棋牌桌销量：</span>
					<el-input class="shop-amend2-page__form-control margin15" v-model="sales" placeholder="请输入棋牌桌销量" type="number"
						:controls="false" autosize></el-input>
				</el-col>
				<el-col :span="12" class="shop-amend2-page__form-item">
					<span class="shop-amend2-page__form-label">推流链接：</span>
					<el-input class="shop-amend2-page__form-control margin15" v-model="warm_reminder" placeholder="请输入推流链接"
						type="text" autosize></el-input>
				</el-col>
			</el-row>
		</div>

		<div class="nf-table-card shop-amend2-page__section-card">
			<div class="shop-amend2-page__section-title">桌台图片</div>
			<div class="shop-amend2-page__upload-row">
				<span class="shop-amend2-page__form-label shop-amend2-page__form-label--fixed">开台前图片：</span>
				<div class="shop-amend2-page__upload-box">
					<el-upload class="avatar-uploader" v-model="goods_image" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess1">
						<img v-if="goods_image" :src="goods_image" class="avatar shop-amend2-page__cover-img" />
						<i v-else class="el-icon-plus avatar-uploader-icon shop-amend2-page__upload-icon"></i>
					</el-upload>
				</div>
			</div>
			<div class="shop-amend2-page__upload-row">
				<span class="shop-amend2-page__form-label shop-amend2-page__form-label--fixed">开台后图片：</span>
				<div class="shop-amend2-page__upload-box">
					<el-upload class="avatar-uploader" v-model="goodsTitleImage"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess2">
						<img v-if="goodsTitleImage" :src="goodsTitleImage" class="avatar shop-amend2-page__cover-img" />
						<i v-else class="el-icon-plus avatar-uploader-icon shop-amend2-page__upload-icon"></i>
					</el-upload>
				</div>
			</div>
		</div>

		<div class="nf-filter-card shop-amend2-page__footer-card">
			<div class="shop-amend2-page__footer-actions">
				<el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回上一页</el-button>
				<el-button size="small" type="primary" icon="el-icon-document" v-loading="tableDataLoading" @click="artiReleass">保存</el-button>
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
	import {
		indexOf
	} from 'lodash'

	export default {
		name: 'Tinymce',
		components: {
			quillEditor,
		},
		data() {
			return {
				content: '',
				type: '',
				title: '',
				price: '',
				goods_image: '',
				goodsTitleImage: '',
				img: '',
				status: '',
				attr: [],
				height: 435,
				// 富文本内容
				quillOptions: quillConfig,

				//台球馆套餐id值
				tcitem: [],
				package_price: '',
				statusmain: [],
				store_lable: [],
				bq: '',
				goods_attr: '',
				goods_price: '',
				door_pwd: '',
				room_num: '',
				user_time: '',
				warm_reminder: '',
				wifi_pwd: '',
				sales: '',
				channels: '',
				item: [],
				itemid: '',
				tableDataLoading: false,
				goodsCategory:'',
				hourPrice:'',
				goodsType:'',
				minutePrice:'',
				cashPledge:'',
				subscription:'',
				yyToken:'',
				yyId:'',

			}
		},
		methods: {
			// 返回上一级
			prev() {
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
			select(item) {
				this.item.push(item)
				var goodsid = []
				this.item.forEach(index => {
					goodsid.push(index.id)
				})
				var itemidd = this.itemid
				// console.log(itemidd)
				var d = goodsid.toLocaleString();
				var result = d.concat(",", itemidd);
				this.goods_cate_id = result
				console.log(this.goods_cate_id)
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
			handleAvatarSuccess1(file, fileList) {
				this.goods_image = file.data
			},
			handleAvatarSuccess2(file, fileList) {
				this.goodsTitleImage = file.data;
			},
			init() {
				let id = this.$route.query.id
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId
				this.$http({
					url: this.$http.adornUrl('goods/selectGoodsById'),
					method: 'get',
					params: this.$http.adornParams({
						'goodsId': id,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.id = data.data.goodsId;
						this.title = data.data.goodsName
						this.goods_attr = data.data.goodsType
						this.door_pwd = data.data.roomPwd
						this.goods_price = data.data.price
						this.room_num = data.data.roomNo
						this.user_time = data.data.endTime
						this.warm_reminder = data.data.goodsTips
						this.wifi_pwd = data.data.roomWifi
						this.content = data.data.goodsDetails
						if (data.data.productIds) {
							var bixuanid = data.data.productIds
							var d = bixuanid
							this.itemid = bixuanid
							var index1 = d.split(",");
							var number = index1.map(Number)
							this.tcitem = number
						}
						// this.package_price = data.data.package_price
						this.sales = data.data.sales
						this.channels = data.data.channels
						this.goods_image = data.data.goodsCoverImage
						this.goodsTitleImage = data.data.goodsTitleImage
						// if(data.data.goodsCategory){
						// 	this.goodsCategory = Number(data.data.goodsCategory) 
						// }else{
						// 	this.goodsCategory = 1
						// }
						this.goodsType = data.data.goodsType
						this.hourPrice = data.data.hourPrice
						this.minutePrice = data.data.minutePrice
						this.cashPledge = data.data.cashPledge
						this.subscription = data.data.subscription
						this.yyToken = data.data.yyToken
						this.yyId = data.data.yyId
						if (data.data.labels && data.data.labels != '') {
							let goodsLabel = data.data.labels.split(',')
							this.store_lable = goodsLabel
						}
					}
				})
			},
			//台球桌套餐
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
					this.tableDataLoading = false
					let returnData = data.data;
					this.statusmain = returnData
				})
			},
			artiReleass() {
				let storeId = this.$route.query.storeId
				let merchantId = this.$route.query.merchantId


				if (this.goodsCategory == 1) {
					if (this.title == "") {
						this.$notify({
							title: "提示",
							duration: 1800,
							message: "请输入台球桌标题",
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
							message: "请输入棋牌桌标题",
							type: "warning",
						});
						return;
					}
				}

				if (this.hourPrice === "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入小时价",
						type: "warning",
					});
					return;
				}
				if (this.minutePrice === "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入分钟价",
						type: "warning",
					});
					return;
				}
				if (this.cashPledge === "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入押金",
						type: "warning",
					});
					return;
				}
				if (this.subscription === "") {
					this.$notify({
						title: "提示",
						duration: 1800,
						message: "请输入预约价格",
						type: "warning",
					});
					return;
				}
				// if (this.channels === "" || this.channels == null) {
				// 	this.$notify({
				// 		title: "提示",
				// 		duration: 1800,
				// 		message: "请输入子设备下的通道号",
				// 		type: "warning",
				// 	});
				// 	return;
				// }

				// if (this.warm_reminder == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入提示信息',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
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
				// if (this.goodsLabel == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入标签',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				this.tableDataLoading = true
				let id = this.$route.query.id
				this.$http({
					url: this.$http.adornUrl("goods/updateGoods "),
					method: "post",
					data: this.$http.adornData({
						'goodsId': id,
						'tearoomId': storeId,
						'goodsName': this.title,
						'goodsType': this.goods_attr,
						'price': this.goods_price,
						'roomPwd': this.door_pwd,
						'goodsCoverImage': this.goods_image,
						'goodsTitleImage': this.goodsTitleImage,
						'goodsDetails': this.content,
						'roomNo': this.room_num,
						'endTime': this.user_time,
						'goodsTips': this.warm_reminder,
						'roomWifi': this.wifi_pwd,
						'productIds': this.tcitem.toString(), //台球桌套餐id
						'labels': goodsLabel, //标签
						'sales': this.sales,
						'channels': this.channels,
						'goodsCategory':this.goodsCategory,
						'hourPrice': this.hourPrice,
						'minutePrice': this.minutePrice,
						'cashPledge': this.cashPledge,
						'subscription': this.subscription,
						'yyToken': this.yyToken,
						'yyId': this.yyId,
						'goodsType':this.goodsType,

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
								this.tableDataLoading = false
								this.title = "";
								this.type = "";
								this.merchants = "";
								this.goods_price = "";
								this.door_pwd = "";
								this.goods_attr = "";
								this.content = "";
								this.postagePrice = "";
								this.store_type_id = "";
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
								this.$router.push({
									path: '/merchIncome',
									query: {
										storeId: storeId,
										merchantId: merchantId,
										activeName: 'shop'
									}
								});
							}
						})
					}

				});
			},
		},
		mounted() {
			this.goodsCategory = this.$route.query.goodsCategory
			this.init()
			this.getshoptc()
		},
	}
</script>

<style scoped="scoped">
.shop-amend2-page {
	overflow-x: hidden;
	padding-bottom: 16px;
}

.shop-amend2-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.shop-amend2-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.shop-amend2-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.shop-amend2-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.shop-amend2-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.shop-amend2-page__section-card {
	margin-bottom: 12px;
}

.shop-amend2-page__section-card:last-of-type {
	margin-bottom: 0;
}

.shop-amend2-page__section-title {
	margin-bottom: 12px;
	padding-left: 10px;
	font-size: 15px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
	border-left: 3px solid var(--nf-brand, #ff3530);
}

.shop-amend2-page__form-row {
	margin-bottom: 4px;
}

.shop-amend2-page__form-item {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	margin-bottom: 12px;
	min-width: 0;
}

.shop-amend2-page__form-label {
	flex-shrink: 0;
	width: 120px;
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.shop-amend2-page__form-label--fixed {
	width: 100px;
	text-align: right;
}

.shop-amend2-page__form-control {
	flex: 1;
	min-width: 0;
	max-width: 360px;
}

.shop-amend2-page__upload-row {
	display: flex;
	align-items: center;
	margin-bottom: 16px;
	gap: 12px;
}

.shop-amend2-page__upload-box {
	width: 148px;
	height: 148px;
	background-color: #fbfdff;
	border: 1px dashed var(--nf-border, #c0ccda);
	border-radius: 6px;
	text-align: center;
	line-height: 148px;
}

.shop-amend2-page__cover-img {
	width: 140px;
	height: 140px;
}

.shop-amend2-page__upload-icon {
	font-size: 28px;
	color: #8c939d;
}

.shop-amend2-page__footer-card {
	margin-bottom: 0;
}

.shop-amend2-page__footer-actions {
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
	transition: opacity .3s;
}

.divhove:hover {
	opacity: 0.8;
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

.imgWrap .avatar-uploader .el-upload {
	width: 60px;
}

.shop-amend2-page >>> .el-input__inner:focus,
.shop-amend2-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.shop-amend2-page__form-control {
		width: 100%;
		max-width: 100%;
	}
}
</style>
