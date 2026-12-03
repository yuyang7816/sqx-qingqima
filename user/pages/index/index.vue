<template>
	<view>
		<view class="top_view">
			<view class="flex justify-between padding" style="padding-bottom: 0rpx;">
				<view class="top_leftView" style="background: none;" @tap="goCityList">
					<u-icon name="map-fill" color="#000" size="20"></u-icon>
					<view class="leftview_texts">{{cityText}}</view>
				</view>
				<view class="search_view">
					<u--input placeholder="请输入商户名称" prefixIcon="search" border="none"
						prefixIconStyle="font-size: 22px;color: #909399" placeholderStyle="font-size: 24rpx;"
						v-model="keyWord" @confirm="goSearch"></u--input>
				</view>
				<view class="top_leftView" @tap="checkCurrent" v-if="current == 1">
					<image src="/static/images/address.png"></image>
					<view class="leftview_text">地图</view>
				</view>
				<view class="top_leftView" @tap="checkCurrent" v-if="current == 2">
					<image src="/static/liebiao.png"></image>
					<view class="leftview_text">列表</view>
				</view>
			</view>
			<view class="flex align-center justify-between" v-if="typeShow">
				<DaDropdownVue2 style="width: 750rpx;" :dropdownMenu="dropdownMenuList" :cityName="cityName"
					:typeName="typeName" @confirm="handleConfirm" @close="handleClose" @open="handleOpen"
					:cityList="cityList" @showDate="showDateChoose">
				</DaDropdownVue2>
			</view>
		</view>

		<view class="list_item" v-for="(item,index) in list" v-if="current == 1" @tap="goDetail(item.companyId)">
			<image :src="item.companyCoverImg ? item.companyCoverImg : '/static/logo.png'" mode="aspectFill"></image>
			<view class="margin-left-sm">
				<view class="item_name">{{item.companyName}}</view>
				<view class="item_text">总负责人：{{item.companyUserName}}</view>
				<view class="item_text">
					联系电话：<text>{{item.companyUserPhone ? (item.companyUserPhone.substring(0,3) + '******' + item.companyUserPhone.substring(9,11)) : ''}}</text>
				</view>
				<view class="item_text">地址：{{item.companyCity}}{{item.companyDistrict}}{{item.companyAddress}}</view>
			</view>
		</view>


		<view class="" v-if="current == 2">
			<map style="width: 100%; height: 78vh;" :latitude="latitude" :longitude="longitude" :markers="covers"
				@callouttap="qpClick"></map>
		</view>

		<empty v-if="list.length == 0 && current == 1"></empty>
		
		<u-popup :show="cityShow" @close="cityShow = false" mode="bottom" round="24" bgColor="transparent">
			<view class="bm_ppview">
				<view class="bm_ppTitle text-center">选择区县</view>
				<scroll-view scroll-y="true" style="width: 100%;height: 450rpx;margin-top: 30rpx;">
					<view class="flex flex-wrap justify-between">
						<view class="pp_itemview" v-for="(item,index) in cityList" @tap="saveItem(item)">
							{{item.label}}
						</view>
					</view>
				</scroll-view>
			</view>
		</u-popup>

	</view>
</template>

<script>
	import empty from '@/components/empty.vue'
	import DaDropdownVue2 from '@/components/da-dropdown-vue2/index.vue';
	export default {
		components: {
			DaDropdownVue2,
			empty
		},
		data() {
			return {
				cityShow: false,
				cityText: '请选择城市',
				keyWord: '',
				openIndex: -1,
				companyDistrict: '',
				companyServiceType: '',
				typeShow: false,
				latitude: '',
				longitude: '',
				covers: [],
				cityName: '城市区域',
				typeName: '服务类型',
				dropdownMenuList: [{
					title: '综合',
					type: 'cell',
					prop: 'god1',
					showAll: true,
					showIcon: true,
					value: '0', // 默认内容2
					options: [{
							label: '不限',
							value: '0',
						}, {
							label: '新城区',
							value: '1',
						},
						{
							label: '碑林区',
							value: '2'
						},
						{
							label: '莲湖区',
							value: '3'
						},
						{
							label: '灞桥区',
							value: '4',
						},
						{
							label: '未央区',
							value: '5'
						},
						{
							label: '雁塔区',
							value: '6'
						},
						{
							label: '阎良区',
							value: '7',
						},
						{
							label: '临潼区',
							value: '8'
						},
						{
							label: '长安区',
							value: '9'
						},
						{
							label: '高陵区',
							value: '10',
						},
						{
							label: '鄠邑区',
							value: '11'
						},
						{
							label: '蓝田县',
							value: '12'
						},
						{
							label: '周至县',
							value: '13'
						}
					],
				}, {
					title: '服务类型',
					type: 'cell',
					prop: 'god1',
					showAll: true,
					showIcon: true,
					value: '0', // 默认内容2
					options: []
				}],
				cities: [],
				cityList: [],
				current: 1,
				list: [],
				page: 1
			}
		},
		onLoad(e) {
			let wlcityList = this.$queue.getData('wlcityList');
			if (wlcityList) {
				this.cities = wlcityList;
			} else {
				this.loadCities();
			}

			//企业服务类型	1042
			this.$Request.get('/app/common/type/1042').then(res => {
				if (res.code == 0) {
					let typeList = this.$queue.getData('typeList').split(',');

					let data = {
						label: '不限',
						value: 0,
					}
					this.dropdownMenuList[1].options.push(data)

					for (var i = 0; i < typeList.length; i++) {
						let datas = {
							label: typeList[i],
							value: i + 1,
						}
						this.dropdownMenuList[1].options.push(datas)
					}

					this.typeShow = true
				}
			});

			// #ifdef MP-WEIXIN
			if (e.scene) {
				const scene = decodeURIComponent(e.scene);
				this.$queue.setData('inviterCode', scene.split(',')[0]);
			}
			// #endif
			// 获取邀请码保存到本地
			if (e.invitation) {
				this.$queue.setData('inviterCode', e.invitation);
			}


			let that = this
			uni.getLocation({
				type: 'gcj02', //wgs84  gcj02
				success: function(res) {
					//根据定位的经纬度获取城市名称
					console.log(res)
					that.lat = res.latitude
					that.lng = res.longitude
					that.getCityDetail(that.lat, that.lng);
				},
				fail: function() {
					console.log('获取地址失败')
				}
			})
		},
		onShow() {
			this.page = 1
			this.getList();

			let cityNames = this.$queue.getData('city');
			if (cityNames) {
				this.cityText = cityNames
				if (this.cities && this.cities.length > 0) {
					this.cityName = '城市区域'
					this.getDistrictsByCity(this.cityText)
				}
			}
		},
		onShareAppMessage(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.bgImg
			}
		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.bgImg
			}
		},
		methods: {
			saveItem(item){
				console.log(item)
				this.companyDistrict = item.label;
				this.cityName = item.label;
				if (item.label === '不限') {
					this.companyDistrict = '';
					this.cityName = '城市区域';
				} else {
					this.companyDistrict = item.label;
					this.cityName = item.label;
				}
				this.cityShow = false
				this.page = 1;
				this.getList();
			},
			loadCities() {
				// 假设数据存储在static/data/cities.json中
				uni.request({
					// url: '/static/provinces.js', // 或者使用网络地址，例如：'https://yourserver.com/api/cities'
					url: 'https://qqm.xianmxkj.com/provinces.js', // 或者使用网络地址，例如：'https://yourserver.com/api/cities'
					dataType: 'json',
					success: (res) => {
						if (res.statusCode === 200) {
							this.cities = res.data;
							this.$queue.setData('wlcityList', this.cities)
							// this.cities = Object.entries(res.data);
						}
					}
				});
			},
			getDistrictsByCity(cityName) {
				const city = this.cities.findIndex(c => c.name === cityName);
				if (city != -1) {
					// console.log(this.cities[city].districtAndCounty)
					this.cityList = [];

					let data = {
						label: '不限',
						value: 0,
					}
					this.cityList.push(data)

					for (var i = 0; i < this.cities[city].districtAndCounty.length; i++) {
						let datas = {
							label: this.cities[city].districtAndCounty[i],
							value: i + 1,
						}
						this.cityList.push(datas)
					}

				}
			},
			goCityList() {
				uni.navigateTo({
					url: '/pages/index/citys/cityList'
				});
			},
			getCityDetail(lat, lng) {
				this.$Request.getT('/app/Login/selectCity?lat=' + lat + '&lng=' + lng).then(res => {
					if (res.code == 0) {
						uni.setStorageSync('lat', lat)
						uni.setStorageSync('lng', lng)
						uni.setStorageSync('city', res.data.city)
						this.cityText = res.data.city
						
						if (this.cities && this.cities.length > 0) {
							this.cityName = '城市区域'
							this.getDistrictsByCity(this.cityText)
						}
					}
				});
			},
			qpClick(e) {
				console.log(e, '123456')
				this.goDetail(e.detail.markerId);
			},
			goSearch() {
				this.page = 1
				this.getList();
			},
			getList() {
				this.$Request.getT('/app/company/selectCompanyList?page=' + this.page + '&companyName=' + this
					.keyWord + '&limit=10&status=2&companyServiceType=' + this.companyServiceType +
					'&companyDistrict=' +
					this
					.companyDistrict).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							this.list = [];
							this.covers = [];
						}

						res.data.list.forEach(d => {
							let cover = {
								latitude: d.latitude,
								longitude: d.longitude,
								width: 30,
								height: 36,
								id: d.companyId,
								iconPath: '/static/dingwei.png',
								callout: { //自定义标记点上方的气泡窗口 点击有效
									content: d.companyName, //文本
									color: '#333333', //文字颜色
									fontSize: 10, //文本大小
									padding: 10, //附近留白
									borderRadius: 6, //边框圆角
									bgColor: '#FFFFFF', //背景颜色
									display: 'ALWAYS', //常显
								},
							}
							this.covers.push(cover)
							this.list.push(d);
						});
					}

					uni.stopPullDownRefresh()
				});
			},
			handleConfirm(item) {
				// console.log('handleConfirm ==>', item)
				// return;
				if (this.openIndex == 0) {
					this.companyDistrict = item.god1;
					this.cityName = item.god1;
					if (this.dropdownMenuList[this.openIndex].options[item.god1].label === '不限') {
						this.companyDistrict = '';
						this.cityName = '城市区域';
					} else {
						this.companyDistrict = this.dropdownMenuList[this.openIndex].options[item.god1].label;
						this.cityName = this.dropdownMenuList[this.openIndex].options[item.god1].label;
					}

				} else {
					if (this.dropdownMenuList[this.openIndex].options[item.god1].label === '不限') {
						this.companyServiceType = '';
						this.typeName = '服务类型';
					} else {
						this.typeName = this.dropdownMenuList[this.openIndex].options[item.god1].label;
						this.companyServiceType = this.dropdownMenuList[this.openIndex].options[item.god1].label;
					}
				}
				this.page = 1;
				this.getList();
			},
			handleClose(v, callbackMenuList) {
				console.log('handleClose ==>', v, callbackMenuList)
				if(this.openIndex == 0){
					this.cityShow = true;
				}
			},
			handleOpen(v) {
				console.log('handleOpen ==>', v)
				this.openIndex = v;
				if(this.openIndex == 0){
					this.cityShow = true;
				}
			},
			goDetail(companyId) {
				let token = this.$queue.getData('token');
				if (token) {
					uni.navigateTo({
						url: '/pages/index/enterpriseDetail?id=' + companyId
					});
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					});
				}
			},
			checkCurrent() {
				let that = this;
				this.page = 1;
				this.getList();
				if (this.current == 1) {
					uni.getLocation({
						type: 'gcj02', //返回可以用于uni.openLocation的经纬度
						success: function(res) {
							console.log(res)
							that.latitude = res.latitude;
							that.longitude = res.longitude;
						},
						fail(e) {
							uni.showModal({
								title: '温馨提示',
								content: '您的定位权限未开启，请开启后再来刷新操作吧！',
								showCancel: true,
								cancelText: '取消',
								confirmText: '确认',
								success: res => {
									if (res.confirm) {
										// #ifdef MP-WEIXIN
										uni.openSetting({ // 打开设置页
											success(rea) {
												console.log(rea.authSetting)
											}
										});
										// #endif
									}
								}
							});
						}
					});

					this.current = 2;
				} else {
					this.current = 1;
				}
			}
		},
		onReachBottom: function() {

		},
		onPullDownRefresh: function() {},
	}
</script>

<style lang="scss">
	page {
		background: #F5F5F7;
	}
	
	.bm_ppview {
		width: 750rpx;
		height: 605rpx;
		background: #FFFFFF;
		border-radius: 24px 24px 0px 0px;
		padding: 40rpx 16rpx;
	
		.bm_ppTitle {
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 30rpx;
			color: #333333;
		}
	
		.pp_itemview {
			// width: 686rpx;
			// height: 90rpx;
			width: fit-content;
			padding: 20rpx 30rpx;
			background: #F2F2F2;
			border-radius: 24rpx;
			margin: 20rpx 10rpx 0rpx 10rpx;
		}
	}

	.list_item {
		width: 686rpx;
		height: 216rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		padding: 20rpx;
		display: flex;
		margin: 0 auto;
		margin-top: 20rpx;
		align-items: center;

		image {
			width: 229rpx;
			height: 164rpx;
			border-radius: 12rpx;
		}

		.item_name {
			font-family: Microsoft YaHei;
			font-weight: bold;
			font-size: 32rpx;
			color: #232323;
			width: 396rpx;
			white-space: nowrap;
			text-overflow: ellipsis;
			overflow: hidden;
		}

		.item_text {
			font-family: Source Han Sans CN;
			font-weight: 400;
			font-size: 26rpx;
			color: #232323;
			margin-top: 10rpx;
			width: 396rpx;
			white-space: nowrap;
			text-overflow: ellipsis;
			overflow: hidden;

			text {
				color: #FF7C1A;
			}
		}
	}

	.top_view {
		width: 750rpx;
		height: 180rpx;
		background: #FFFFFF;

		.search_view {
			width: 390rpx;
			height: 70rpx;
			background: #F7F7F7;
			border-radius: 35rpx;
			display: flex;
			align-items: center;
			padding: 0 20rpx;
		}

		.top_leftView {
			width: 140rpx;
			height: 64rpx;
			background: #F7F7F7;
			border-radius: 50rpx;
			display: flex;
			align-items: center;
			padding: 0rpx 10rpx;


			image {
				width: 50rpx;
				height: 50rpx;
			}

			.leftview_text {
				font-family: PingFang SC;
				font-weight: bold;
				font-size: 24rpx;
				color: #1A1A1A;
				margin-left: 12rpx;
			}

			.leftview_texts {
				font-family: PingFang SC;
				font-weight: bold;
				font-size: 24rpx;
				color: #1A1A1A;
				width: 100rpx;
				text-overflow: ellipsis;
				white-space: nowrap;
				overflow: hidden;
				text-align: left;
			}
		}
	}
</style>