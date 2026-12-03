<script>
	export default {
		onLaunch: function() {
			console.log('App Launch')
			setInterval(d => { //定时器，定时去调取聊天未读消息
				let userId = uni.getStorageSync('userId')
				if (userId) {
					this.$Request.getT('/app/chat/selectChatCount').then(res => {
						if (res.code == 0) {
							let num = res.data.messageCount ? res.data.messageCount : 0
							uni.setStorageSync('adminmessageCount', num)
							// this.$store.commit('setTagNum', num)
							if (num == 0) {
								uni.removeTabBarBadge({
									index: 3
								})
								return;
							}
							uni.setTabBarBadge({
								index: 3,
								text: ''+num
							})
						}else{
							uni.setStorageSync('adminmessageCount', 0)
							uni.removeTabBarBadge({
								index: 3
							})
						}
					});
				} else {
					uni.setStorageSync('adminmessageCount', 0)
					uni.removeTabBarBadge({
						index: 3
					})
				}
			}, 3000);

		},
		onExit() {


		},
		onShow: function() {
			// 客服联系方式 1手机号 2企业客服 3二维码客服
			this.$Request.get('/app/common/type/618').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefu', res.data.value);
				}
			});
			// 客服手机号 619
			this.$Request.get('/app/common/type/619').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuPhone', res.data.value);
				}
			});
			// 企业微信AppId 617
			this.$Request.get('/app/common/type/617').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuAppId', res.data.value);
				}
			});
			//企业微信链接 616
			this.$Request.get('/app/common/type/616').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuUrl', res.data.value);
				}
			});
			//企业服务类型	1042
			this.$Request.get('/app/common/type/1042').then(res => {
				if (res.code == 0) {
					this.$queue.setData('typeList', res.data.value);
				}
			});
		},
		onHide: function() {
			console.log('App Hide')
		}
	}
</script>

<style lang="scss">
	/*每个页面公共css */
	@import "uview-ui/index.scss";
	@import 'components/colorui/main.css';
	@import 'components/colorui/icon.css';
	@import './static/css/simplepro.css';

	page {
		background-color: #FFFFFF;
		color: #343546;
	}

	.bg {
		background-color: #F7F7F7;
	}
</style>