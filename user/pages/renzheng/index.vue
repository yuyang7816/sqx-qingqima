<template>
	<view style="padding-bottom: 100upx;" v-if="XCXIsSelect != '否'">
		<view class="padding-lr padding-top text-38" style="color: #999999;" v-if="form.status && form.status == 1">
			正在审核，请耐心等待...</view>
		<view class="padding-lr padding-top text-38" style="color: #FF6224;" v-if="form.status && form.status == 2">
			已通过审核...</view>
		<view class="padding-lr padding-top text-38" style="color: #FF6224;" v-if="form.status && form.status == 3">
			审核失败，请更改信息后重新提交...</view>
		<view class=" padding bg radius margin">
			<u--form labelWidth="100" :model="form" ref="uForm" labelPosition="top" :label-style='lableStyle'>
				<u-form-item label="企业名称" borderBottom>
					<u--input placeholder="请输入企业名称" v-model="form.companyName" border="none" />
				</u-form-item>
				<u-form-item label="总负责人" borderBottom>
					<u--input border="none" placeholder="请填写（必填）" v-model="form.companyUserName" />
				</u-form-item>
				<u-form-item label="联系电话" borderBottom>
					<u--input border="none" placeholder="请填写（必填）" v-model="form.companyUserPhone" type="number"
						maxlength="11" />
				</u-form-item>
				<u-form-item label="服务类型" borderBottom @click="typeShow = true">
					<u--input border="none" disabled placeholder="请选择服务类型" style="pointer-events: none;"
						disabledColor="#FFFFFF" v-model="form.companyServiceType" />
				</u-form-item>
				<u-form-item label="地址" borderBottom @click="getAddress()">
					<u--input border="none" disabled placeholder="请选择企业位置" style="pointer-events: none;"
						disabledColor="#FFFFFF" v-model="form.address" />
				</u-form-item>
				<u-form-item label="详细地址" borderBottom>
					<u--input border="none" placeholder="请输入详细位置" v-model="form.companyAddress" />
				</u-form-item>
				<u-form-item label="企业介绍" :border-bottom='false'>
					<view style="padding: 20rpx 0rpx;border-radius: 20rpx;width: 100%;">
						<u--textarea v-model="form.companyDetails"
							style="border: none;font-size: 26rpx;background: #F5F5F5;font-size:24rpx;"
							placeholder="请介绍一下您的企业" height="100" maxlength="-1"></u--textarea>
					</view>
				</u-form-item>
			</u--form>
		</view>

		<view class=" padding bg radius margin" v-for="(item,index) in form.companyPeopleList">
			<view class="flex justify-between" v-if="index == 0">
				<view class="text-lg text-bold text-lg">其他联系信息</view>
				<image src="/static/addItem.png" style="width: 42rpx;height: 42rpx;" @tap="addItem"></image>
			</view>

			<view class="flex justify-between" v-if="index != 0">
				<view class="text-lg text-bold text-lg">信息{{index + 1}}</view>
				<image src="/static/jianItem.png" style="width: 42rpx;height: 42rpx;" @tap="clearItem(index)"></image>
			</view>

			<u--form labelWidth="100" ref="uForm" labelPosition="top" :label-style='lableStyle'>
				<view class="">

					<u-form-item label="联系岗位" borderBottom>
						<u--input placeholder="请输入联系岗位" v-model="item.companyPositionName" border="none" />
					</u-form-item>
					<u-form-item label="联系人姓名" borderBottom>
						<u--input border="none" placeholder="请填写（必填）" v-model="item.companyPositionUserName" />
					</u-form-item>
					<u-form-item label="联系电话">
						<u--input border="none" placeholder="请填写（必填）" v-model="item.companyPositionPhone" type="number"
							maxlength="11" />
					</u-form-item>

				</view>
			</u--form>
		</view>

		<view class=" padding bg radius margin">
			<view class="text-lg text-bold">封面图照片</view>
			<view class="flex" style="overflow: hidden;flex-direction: initial;">
				<view class="margin-top flex margin-right-sm" v-if="form.companyCoverImg">
					<view class="flex" style="width: 680rpx;height: 320rpx;margin-right: 10rpx;position: relative;">
						<image :src="form.companyCoverImg" style="width: 100%;height: 100%;"></image>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;" @click="frontRemove()">
							<u-icon name="close-circle-fill" color="#2FB57A" size="50rpx"></u-icon>
						</view>
					</view>
				</view>
				<view class="margin-top" @click="addImage()" v-if="!form.companyCoverImg">
					<view style="width: 680rpx;height: 320rpx;background: #f4f5f6;"
						class="flex justify-center align-center">
						<view>
							<view class="text-center">
								<image src="../../static/images/add.png" style="width: 65rpx;height: 55rpx;">
								</image>
							</view>
							<view class="text-center">封面图照片</view>
						</view>
					</view>
				</view>
			</view>

			<view class="text-lg margin-top-sm">详情图（可多张）</view>
			<view class="flex" style="overflow: hidden;flex-wrap: wrap;">
				<view class="margin-top flex margin-right-sm flex-wrap" v-if="form.companyDetailsImgs.length">
					<view class="flex" style="width: 200rpx;height: 200rpx;margin-right: 2rpx;position: relative;"
						v-for="(image,index) in form.companyDetailsImgs" :key="index">
						<image :src="image" style="width: 100%;height: 100%;"></image>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;"
							@click="removeImg(index)">
							<u-icon name="close-circle-fill" color="#2FB57A" size="50rpx"></u-icon>
						</view>
					</view>
				</view>
				<view class="margin-top" @click="addImages()" v-if="form.companyDetailsImgs.length<6">
					<view style="width: 200rpx;height: 200rpx;background: #f4f5f6;"
						class="flex justify-center align-center">
						<view>
							<view class="text-center">
								<image src="../../static/images/add.png" style="width: 65rpx;height: 55rpx;">
								</image>
							</view>
							<view class="text-center">添加图片</view>
						</view>
					</view>
				</view>
			</view>




		</view>
		<view class="tabbar" @click="submit()" v-if="form.status === '' || form.status == 3">提交信息</view>

		<u-action-sheet :actions="actionSheetList" title="服务类型" :show="typeShow" @select="clickTypeShow"
			@close="closeTypeShow"></u-action-sheet>
		<!-- 服务类型选择 -->
		<!-- <u-action-sheet :list="actionSheetList" v-model="show" @click="actionSheetCallback"></u-action-sheet> -->

	</view>
</template>

<script>
	import configdata from '../../common/config.js';

	export default {
		data() {
			return {
				actionSheetList: [],
				typeShow: false,
				form: {
					userId: '',
					companyType: '',
					companyName: '',
					companyUserName: '',
					companyUserPhone: '',
					companyProvince: '',
					companyCity: '',
					companyDistrict: '',
					companyAddress: '',
					longitude: '',
					companyServiceType: '',
					latitude: '',
					status: '',
					companyCoverImg: '', //封面图
					companyDetailsImg: '', //详情图
					companyDetailsImgs: [], //详情图
					companyDetails: '', //公司介绍
					companyPeopleList: [{
						companyPositionName: '', //公司岗位名称
						companyPositionUserName: '', //岗位用户名
						companyPositionPhone: '', //用户电话
					}],
					address: '',
				},
				// disabled: false,
				lableStyle: {
					color: '#000000',
					fontSize: '32rpx',
					fontWeight: 'bold',
					width: '500rpx'
				},
				XCXIsSelect: '否'
			}
		},
		onLoad(e) {
			let typeList = this.$queue.getData('typeList').split(',');
			for (var i = 0; i < typeList.length; i++) {
				let data = {
					name: typeList[i]
				}
				this.actionSheetList.push(data)
			}

			if (e.authentication) {
				this.form.companyType = e.authentication;
			}

			this.XCXIsSelect = this.$queue.getData("XCXIsSelect");
			if (this.XCXIsSelect != '否') {
				uni.setNavigationBarTitle({
					title: '身份认证'
				})
			} else {
				uni.setNavigationBarTitle({
					title: '关于我们'
				})
			}
			if (e.id) {
				this.typeId = e.id;
			}
			this.getUserInfo()

			// #ifdef APP
			this.openLists = [{
					image: '../../static/images/icon_weixin.png',
					text: '微信',
					id: 1
				}, {
					image: '../../static/images/zhifubao.png',
					text: '支付宝',
					id: 2
				}],
				this.openWay = 1;
			// #endif

			// #ifdef MP-WEIXIN
			this.openLists = [{
					image: '../../static/images/icon_weixin.png',
					text: '微信',
					id: 1
				}],
				this.openWay = 1;
			// #endif

			// #ifdef H5
			this.openLists = [{
				image: '../../static/images/zhifubao.png',
				text: '支付宝',
				id: 2
			}]
			this.openWay = 2;
			// #endif
		},
		onShow() {
			// this.Getmoney()

		},
		methods: {
			clickTypeShow(e) {
				this.typeShow = false;
				this.form.companyServiceType = e.name
			},
			closeTypeShow(e) {
				this.typeShow = false;
			},
			clearItem(index) {
				this.form.companyPeopleList.splice(index, 1)
			},
			addItem() {
				let listItem = {
					companyPositionName: '', //公司岗位名称
					companyPositionUserName: '', //岗位用户名
					companyPositionPhone: '', //用户电话
				}

				this.form.companyPeopleList.push(listItem)
			},
			getUserInfo() {
				let userId = uni.getStorageSync('userId')
				this.$Request.getT('/app/company/selectCompanyByUserId?userId=' + userId).then(res => {
					if (res.code == 0 && res.data) {
						if (res.data.companyDetailsImg) {
							res.data.companyDetailsImgs = res.data.companyDetailsImg.split(',')
						}
						this.form = res.data;

						this.form.address = res.data.companyProvince + '' + res.data.companyCity + '' + res.data
							.companyDistrict

					}
				});
			},
			addImages(e) {
				let that = this
				let urlName = 'https://shifu.liyuedaojia.com/sqx_fast/alioss/upload';
				uni.chooseImage({
					count: 6,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								url: urlName,
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									if (that.form.companyDetailsImgs.length <= 5) {
										that.form.companyDetailsImgs.push(JSON.parse(uploadFileRes
												.data)
											.data)
									}
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			frontRemove() {
				this.form.companyCoverImg = ''
			},
			removeImg(index) {
				this.form.companyDetailsImgs.splice(index, 1)
			},
			getAddress() {
				let that = this
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);


						// companyProvince: '',
						// companyCity: '',
						// companyDistrict: '',
						// companyAddress:'',

						that.form.companyAddress = res.name
						that.form.latitude = res.latitude
						that.form.longitude = res.longitude
						that.getCityDetail(res.latitude, res.longitude)
					}
				});
			},
			getCityDetail(lat, lng) {
				let that = this
				this.$Request.getT('/app/Login/selectCity?lat=' + lat + '&lng=' + lng).then(res => {
					if (res.code == 0) {
						that.form.companyProvince = res.data.province
						that.form.companyCity = res.data.city
						that.form.companyDistrict = res.data.district
						that.form.address = res.data.province + '' + res.data.city + '' + res.data.district
					}
				});
			},
			submit() {
				this.$queue.showLoading('提交中...')
				this.form.companyDetailsImg = this.form.companyDetailsImgs.toString();
				this.form.userId = this.$queue.getData('userId');

				if (!this.form.companyName) {
					uni.hideLoading();
					uni.showToast({
						title: '请输入公司名称',
						icon: 'none',
						duration: 1000
					})
					return;
				}

				if (!this.form.companyUserName) {
					uni.hideLoading();
					uni.showToast({
						title: '请输入总负责人',
						icon: 'none',
						duration: 1000
					})
					return;
				}

				if (!this.form.companyUserPhone) {
					uni.hideLoading();
					uni.showToast({
						title: '请输入联系电话',
						icon: 'none',
						duration: 1000
					})
					return;
				}


				if (!this.form.address) {
					uni.hideLoading();
					uni.showToast({
						title: '请选择地址',
						icon: 'none',
						duration: 1000
					})
					return;
				}

				if (!this.form.companyAddress) {
					uni.hideLoading();
					uni.showToast({
						title: '请输入详细地址',
						icon: 'none',
						duration: 1000
					})
					return;
				}

				if (!this.form.companyDetails) {
					uni.hideLoading();
					uni.showToast({
						title: '请输入企业介绍',
						icon: 'none',
						duration: 1000
					})
					return;
				}


				for (var i = 0; i < this.form.companyPeopleList.length; i++) {
					if (!this.form.companyPeopleList[i].companyPositionName) {
						uni.hideLoading();
						uni.showToast({
							title: '请输入信息' + (i + 1) + '的联系岗位',
							icon: 'none',
							duration: 1000
						})
						return;
					}

					if (!this.form.companyPeopleList[i].companyPositionUserName) {
						uni.hideLoading();
						uni.showToast({
							title: '请输入信息' + (i + 1) + '的联系人姓名',
							icon: 'none',
							duration: 1000
						})
						return;
					}

					if (!this.form.companyPeopleList[i].companyPositionPhone) {
						uni.hideLoading();
						uni.showToast({
							title: '请输入信息' + (i + 1) + '的联系电话',
							icon: 'none',
							duration: 1000
						})
						return;
					}
				}






				if (!this.form.companyCoverImg) {
					uni.hideLoading();
					uni.showToast({
						title: '请上传封面图照片',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				if (!this.form.companyDetailsImg) {
					uni.hideLoading();
					uni.showToast({
						title: '请上传详情图',
						icon: 'none',
						duration: 1000
					})
					return;
				}


				this.$Request.postJson("/app/company/insertCompany", this.form).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						uni.showToast({
							title: '认证提交成功！',
							icon: 'none'
						})
						setTimeout(function() {
							uni.switchTab({
								url: '/pages/my/index'
							})
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			addImage() {
				let that = this
				uni.chooseImage({
					count: 1,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								url: 'https://shifu.liyuedaojia.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									that.form.companyCoverImg = JSON.parse(uploadFileRes.data).data
									uni.hideLoading();

								}
							});
						}
					}
				})
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
		}
	}
</script>

<style>
	page {
		background-color: #F5F7FF;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.footer {
		padding-left: 30upx;
		font-size: 24upx;
		color: #666666;
		text-align: center;
		display: flex;
		margin-bottom: 20rpx;
	}

	.u-input__input {
		color: balck !important;
	}

	.title_btn {
		height: 78upx;
		line-height: 78upx;
		/* background: #f7f7f7; */
	}

	.tabbar {
		width: 690upx;
		height: 88upx;
		background: linear-gradient(27deg, #FF6224, #FE9E62);
		border-radius: 50upx;
		margin: 0 auto;
		text-align: center;
		line-height: 88upx;
		color: #FFFFFF;
	}

	.popup_pay {

		width: 100%;
		position: relative;
		padding-bottom: 45rpx;
		/* height: 160px; */
		/* #ifndef MP-WEIXIN */
		/* height: 130px; */
		/* #endif */

	}

	.pay_btn {
		width: 90%;
		margin: 0 auto;
		text-align: center;
		background: #1777FF;
		height: 80rpx;
		border-radius: 16rpx;
		color: #ffffff;
		line-height: 80rpx;

	}

	.hb {
		/* #ifdef H5 */
		padding-bottom: 180rpx;
		/* #endif */
	}

	.bgCol2 {
		color: #557EFD;
	}
</style>