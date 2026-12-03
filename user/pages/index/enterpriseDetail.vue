<template>
	<view class="padding-bottom-lg" v-if="companyDetail.companyName">
		<swiper class="screen-swiper" :circular="true" :autoplay="true" interval="2500" duration="800"
			v-if="swiperList.length > 0">
			<swiper-item v-for="(item,index) in swiperList" :key="index" @tap="goNav(item.url)">
				<image :src="item" class="bannerImg" mode="aspectFill"></image>
			</swiper-item>
		</swiper>

		<view class="item_view">
			<view class="item_title">{{companyDetail.companyName}}</view>
			<view style="color: #FF7735;margin-top: 30rpx;font-size: 26rpx;font-weight: bold;">公司简介:</view>
			<view class="margin-top-sm">
				{{companyDetail.companyDetails}}
			</view>
		</view>

		<view class="game_address" v-if="companyDetail.companyAddress">
			<image src="https://huodong.xianmxkj.com/file/uploadPath/2023/09/28/8be2af91af46810e6a4dd1897ccc48ce.png"
				class="game_image"></image>
			<view class="game_itemview">
				<view class="game_addtext">公司地址：</text> {{companyDetail.companyAddress}}</view>
				<image class="dh_image"
					src="https://huodong.xianmxkj.com/file/uploadPath/2023/09/28/cb47cbd8d8994311a94044058633b661.png"
					@click="openMap()"></image>
			</view>


		</view>

		<view class="item_view" v-for="(item,index) in companyDetail.companyPeopleList"
			v-if="companyDetail.companyPeopleList && companyDetail.companyPeopleList.length > 0">
			<view class="bq_view">联系信息</view>
			<view class="margin-top-xl">
				<view class="flex justify-between">
					<view class="item_btLeft">{{item.companyPositionName}}</view>
					<view class="item_btRight">{{item.companyPositionUserName}}</view>
				</view>
				<view class="flex justify-between margin-top-lg" @tap="callPhone(item.companyPositionPhone)">
					<view class="item_btLeft">联系电话</view>
					<view class="flex align-center">
						
					<view class="item_btRight" style="color: #3D6CFE;">
						{{item.companyPositionPhone ? (item.companyPositionPhone.substring(0,3) + '******' + item.companyPositionPhone.substring(9,11)) : ''}}
					</view>
					<u-icon name="phone-fill" color="#3D6CFE" size="16"></u-icon>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				swiperList: [],
				status: 0,
				companyDetail: {
					companyName: ''
				}
			}
		},
		onLoad(d) {
			if (d.id) {
				this.id = d.id
				this.getDetail();
			}
			this.getUserInfo();
		},
		methods: {
			// 一键导航
			openMap() {
				let latitude = this.companyDetail.latitude
				let longitude = this.companyDetail.longitude
				let name = this.companyDetail.companyProvince + this.companyDetail.companyCity + this.companyDetail
					.companyDistrict + this.companyDetail
					.companyAddress
				let address = this.companyDetail.companyName
				uni.openLocation({
					latitude: latitude - 0, //要去的纬度-地址       
					longitude: longitude - 0, //要去的经度-地址
					name: address, //地址名称
					address: name, //详细地址名称
					success: function() {
						console.log('导航成功');
					},
					fail: function(error) {
						console.log(error)
					}
				});
			},
			getUserInfo() {
				let userId = uni.getStorageSync('userId')
				this.$Request.getT('/app/user/selectUserByUserId?userId=' + userId).then(res => {
					if (res.code == 0 && res.data) {
						this.status = res.data.member ? res.data.member : 0;
					}
				});
			},
			callPhone(phone) {
				if (this.status == 1) {
					uni.makePhoneCall({
						phoneNumber: phone
					})
				} else {
					this.$queue.showToast('请联系客服成为会员后再来操作吧！')
					return;
				}
			},
			getDetail() {
				this.$Request.getT('/app/company/selectCompanyById?companyId=' + this.id).then(res => {
					if (res.code == 0) {
						this.companyDetail = res.data;
						this.swiperList = res.data.companyDetailsImg ? res.data.companyDetailsImg.split(',') : []
					}
				});
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #F6FAFF;
	}

	.bq_view {
		width: 155rpx;
		height: 52rpx;
		background: linear-gradient(90deg, #FFE6BE 0%, #FFDCAF 100%);
		border-radius: 0px 26px 26px 0px;
		position: absolute;
		top: 0rpx;
		left: -10rpx;
		text-align: center;
		line-height: 52rpx;
		font-family: PingFang SC;
		font-weight: 500;
		font-size: 28rpx;
		color: #AD6F1A;
	}

	.item_view {
		width: 686rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 0 auto;
		margin-top: 20rpx;
		padding: 30rpx;
		position: relative;

		.item_btLeft {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 26rpx;
			color: #666666;
		}

		.item_btRight {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 26rpx;
			color: #121212;
			width: 380rpx;
			text-align: right;
		}

		.item_title {
			font-family: PingFang SC;
			font-weight: 800;
			font-size: 32rpx;
			color: #1E1F31;
		}
	}

	.game_address {
		background: #FFFFFF;
		width: 686rpx;
		height: 100rpx;
		border-radius: 24rpx;
		margin: 0 auto;
		// padding: 30rpx;
		margin-top: 20rpx;
		display: flex;
		align-items: center;

		.game_image {
			width: 686rpx;
			height: 100rpx;
			position: absolute;
		}

		.game_itemview {
			position: absolute;
			z-index: 9;
			padding-left: 30rpx;
			display: flex;
			width: 686rpx;
			justify-content: space-between;
			align-items: center;
			padding-right: 20rpx;

			.dh_image {
				width: 128rpx;
				height: 57rpx;
			}

			.game_addtext {
				width: 480rpx;
				font-size: 32rpx;
				font-family: PingFang SC;
				font-weight: bold;
				color: #333333;
				text-overflow: ellipsis;
				white-space: nowrap;
				overflow: hidden;
			}
		}
	}

	.screen-swiper {
		width: 686rpx;
		height: 400rpx;
		border-radius: 32rpx;
		margin: 0 auto;
		margin-top: 20rpx;

		.bannerImg {
			width: 686rpx;
			height: 400rpx;
			border-radius: 32rpx;
		}
	}
</style>