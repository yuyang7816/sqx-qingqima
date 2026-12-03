/**
 * 全站路由配置
 *
 * 建议:
 * 1. 代码中路由统一使用name属性跳转(不使用path属性)
 */
import Vue from 'vue'
import Router from 'vue-router'
import http from '@/utils/httpRequest'
import {isURL} from '@/utils/validate'
import {clearLoginInfo} from '@/utils'

Vue.use(Router)

// 开发环境不使用懒加载, 因为懒加载页面太多的话会造成webpack热更新太慢, 所以只有生产环境使用懒加载
const _import = require('./import-' + process.env.NODE_ENV)

// 全局路由(无需嵌套上左右整体布局)
const globalRoutes = [
	{path: '/404', component: _import('common/404'), name: '404', meta: {title: '404未找到'}},
	{path: '/login', component: _import('common/login'), name: 'login', meta: {title: '登录'}}
]

// 主入口路由(需嵌套上左右整体布局)
const mainRoutes = {
	path: '/',
	component: _import('main'),
	name: 'main',
	redirect: {name: 'home'},
	meta: {title: '主入口整体布局'},
	children: [
		// 通过meta对象设置路由展示方式
		// 1. isTab: 是否通过tab展示内容, true: 是, false: 否
		// 2. iframeUrl: 是否通过iframe嵌套展示内容, '以http[s]://开头': 是, '': 否
		// 提示: 如需要通过iframe嵌套展示内容, 但不通过tab打开, 请自行创建组件使用iframe处理!
		{path: '/home', component: _import('common/home'), name: 'home', meta: {title: '首页'}},
		{path: '/userList', component: _import('user/userList'), name: 'userList', meta: {title: '用户列表', isTab: true}},
		{path: '/allocationList',component: _import('allocation/allocationList'),name: 'allocationList',meta: {title: '配置列表', isTab: true}},
		{path: '/orderCenter',component: _import('orderCenter/orderCenter'),name: 'orderCenter',meta: {title: '订单中心',isTab: true}},
		{path: '/financeList', component: _import('finance/financeList'), name: 'financeList', meta: {title: '财务中心', isTab: true}},
		{path: '/message', component: _import('message/message'), name: 'message', meta: {title: '消息中心', isTab: true}},
		{path: '/messageTwo', component: _import('message/messageTwo'), name: 'messageTwo', meta: {title: '资讯管理', isTab: true}},
		{path: '/messageThree', component: _import('message/messageThree'), name: 'messageThree', meta: {title: '资讯分类', isTab: true}},
		
		
		{path: '/userDetail', component: _import('user/userDetail'), name: 'userDetail', meta: {title: '用户详情', isTab: false}},
		{path: '/userDetail1', component: _import('user/userDetail1'), name: 'userDetail1', meta: {title: '用户详情', isTab: false}},
		{path: '/bannerList', component: _import('banner/bannerList'), name: 'bannerList', meta: {title: '轮播图配置', isTab: true}},
		{path: '/HomeCategory', component: _import('banner/HomeCategory'), name: 'HomeCategory', meta: {title: '首页分类配置', isTab: true}},
		{path: '/HomeChannel', component: _import('banner/HomeChannel'), name: 'HomeChannel', meta: {title: '首页渠道配置', isTab: true}},
		{path: '/materialsList', component: _import('materials/materialsList'), name: 'materialsList', meta: {title: '内容管理', isTab: true}},
		
		{ path: '/comment', component: _import('comment/comment'), name: 'comment', meta: { title: '评价中心',isTab: true} },
		{ path: '/signUpList', component: _import('monthlyCard/signUpList'), name: 'signUpList', meta: { title: '报名申请列表',isTab: false} },
		{ path: '/DonorList', component: _import('monthlyCard/DonorList'), name: 'DonorList', meta: { title: '捐助者申请列表',isTab: false} },
		{ path: '/volunteerList', component: _import('monthlyCard/volunteerList'), name: 'volunteerList', meta: { title: '志愿者申请列表',isTab: false} },
		
		{path: '/schoolMaterials', component: _import('materials/schoolMaterials'), name: 'schoolMaterials', meta: {title: '校园信息', isTab: true}},
		{path: '/signInList', component: _import('materials/signIn'), name: 'signInList', meta: {title: '文章管理', isTab: true}},
		{path: '/BrowsingHistory', component: _import('materials/BrowsingHistory'), name: 'BrowsingHistory', meta: {title: '浏览记录', isTab: true}},
		{path: '/vueMchat',component: _import('vueMchat/vueMchat'),name: 'vueMchat',meta: {title: 'AI工具',isTab: true}},
		{ path: '/chatRecord',component: _import('vueMchat/chatRecord'),name: 'chatRecord',meta: {title: 'AI聊天记录',isTab: true}},

		//  以下为新增的
		{ path: '/wechatList', component: _import('wechat/wechatList'), name: 'wechatList', meta: { title: '微信配置',isTab: true} },
		{ path: '/classifyAdmin', component: _import('selfShop/classifyAdmin'), name: 'classifyAdmin', meta: { title: '商品分类',isTab: true} },
		{ path: '/brandShop', component: _import('selfShop/brandShop'), name: 'brandShop', meta: { title: '商品品牌',isTab: true} },
		{ path: '/shopAdmin', component: _import('selfShop/shopAdmin'), name: 'shopAdmin', meta: { title: '商品管理',isTab: true} },
		{ path: '/shopAdmin1', component: _import('selfShop/shopAdmin1'), name: 'shopAdmin1', meta: { title: '商品管理',isTab: false} },
		{ path: '/specification', component: _import('selfShop/specification'), name: 'specification', meta: { title: '商品规格',isTab: true} },
		{ path: '/shopPublish', component: _import('selfShop/shopPublish'), name: 'shopPublish', meta: { title: '发布商品',isTab: false} },
		{ path: '/shopAmend', component: _import('selfShop/shopAmend'), name: 'shopAmend', meta: { title: '修改商品',isTab: false} },
		{ path: '/orderDetails', component: _import('selfShop/orderDetails'), name: 'orderDetails', meta: { title: '订单详情',isTab: true} },
		{ path: '/discuss', component: _import('selfShop/discuss'), name: 'discuss', meta: { title: '商品评论',isTab: true} },
		{ path: '/virtual', component: _import('virtual/virtual'), name: 'virtual', meta: { title: '虚拟商品',isTab: true} },
		{ path: '/virtualAmend', component: _import('virtual/virtualAmend'), name: 'virtualAmend', meta: { title: '兑换码列表',isTab: false} },
		// { path: '/virtualAmend', component: _import('virtual/virtualAmend'), name: 'virtualAmend', meta: { title: '兑换码列表',isTab: true} },
		{ path: '/coupon', component: _import('coupon/coupon'), name: 'coupon', meta: { title: '优惠券制作',isTab: true} },
		{ path: '/couponissue', component: _import('coupon/couponissue'), name: 'couponissue', meta: { title: '已发布优惠券',isTab: true} },
		{ path: '/couponuser', component: _import('coupon/couponuser'), name: 'couponuser', meta: { title: '优惠券领取记录',isTab: true} },
		{ path: '/couponList', component: _import('coupon/couponList'), name: 'couponList', meta: { title: '卡密管理',isTab: true} },
		{ path: '/couponTg', component: _import('coupon/couponTg'), name: 'couponTg', meta: { title: '兑换列表',isTab: true} },

		// 商家模块
		{ path: '/merchantList', component: _import('merchant/merchantList'), name: 'merchantList', meta: { title: '公司列表',isTab: true} },
		{ path: '/merchantEnter', component: _import('merchant/merchantEnter'), name: 'merchantEnter', meta: { title: '入驻申请',isTab: true} },
		{ path: '/merchDetails', component: _import('merchant/merchDetails'), name: 'merchDetails', meta: { title: '审核详情',isTab: true} },
		{ path: '/merchIncome', component: _import('merchant/merchIncome'), name: 'merchIncome', meta: { title: '台球馆详情',isTab: true} },
		{ path: '/complaint', component: _import('merchant/complaint'), name: 'complaint', meta: { title: '投诉管理',isTab: true} },
		{ path: '/merchantDeposit', component: _import('merchant/merchantDeposit'), name: 'merchantDeposit', meta: { title: '保证金',isTab: true} },
		{ path: '/shopPublish2', component: _import('merchant/shopPublish2'), name: 'shopPublish2', meta: { title: '发布商品',isTab: false} },
		{ path: '/shopAmend2', component: _import('merchant/shopAmend2'), name: 'shopAmend2', meta: { title: '修改商品',isTab: false} },

		//8.15 新增茶 室设备列表
		{ path: '/devices', component: _import('merchant/devices'), name: 'devices', meta: { title: '设备列表',isTab: true} },
		{ path: '/devicedetails', component: _import('merchant/devicedetails'), name: 'devicedetails', meta: { title: '设备详情',isTab: true} },
		{path: '/messageZx', component: _import('message/messageZx'), name: 'messageZx', meta: {title: '注销信息', isTab: true}},
		{path: '/app', component: _import('app/app'), name: 'app', meta: { title: '升级配置', isTab: true } },
		 {path: '/citys', component: _import('vipPrivilege/citys'), name: 'citys', meta: { title: '城市管理',isTab: true} },

		// 2024.03.08 新增
		{path: '/aboutTheBall', component: _import('integral/IntegralGoods'), name: 'aboutTheBall', meta: {title: '报名列表', isTab: true}},
		{path: '/exchangeList', component: _import('integral/exchangeList'), name: 'exchangeList', meta: {title: '充值记录', isTab: true}},
		{ path: '/couponFk', component: _import('integral/coupon'), name: 'couponFk', meta: { title: '发卡管理',isTab: true} },

		// 2024.03.07 无人柜子新增
		{ path: '/commodity', component: _import('commodity/commodity'), name: 'commodity', meta: { title: '展示柜商品管理',isTab: false} },
		{ path: '/displayCabinet', component: _import('commodity/displayCabinet'), name: 'displayCabinet', meta: { title: '展示柜管理',isTab: false} },
		{ path: '/displayCabinetTwo', component: _import('commodity/displayCabinetTwo'), name: 'displayCabinetTwo', meta: { title: '展示柜设备',isTab: true} },
		// 2025.02.10 星际球 新增
		{ path: '/monthlyCard', component: _import('monthlyCard/monthlyCard'), name: 'monthlyCard', meta: { title: '卡券管理',isTab: true} },
		{ path: '/monthlyCardList', component: _import('monthlyCard/monthlyCardList'), name: 'monthlyCardList', meta: { title: '卡券赠送列表',isTab: true} },
		{ path: '/couponKm', component: _import('monthlyCard/coupon'), name: 'couponKm', meta: { title: '卡密管理',isTab: true} },
		{ path: '/paihang', component: _import('monthlyCard/paihang'), name: 'paihang', meta: { title: '开台排行',isTab: false} },
		{path: '/points', component: _import('integral/points'), name: 'points', meta: {title: '积分明细', isTab: true}},
		
		{path: '/memberDetails',component: _import('members/memberDetails'),name: 'memberDetails',meta: {title: '会员卡配置',isTab: true}},
		{path: '/vipPrivilege',component: _import('members/vipPrivilege'),name: 'vipPrivilege',meta: {title: '会员特权',isTab: true}},
		{path: '/locality', component: _import('eventManagement/locality'), name: 'locality', meta: {title: '活动管理', isTab: true}},
		{path: '/ongoingActivities', component: _import('eventManagement/ongoingActivities'), name: 'ongoingActivities', meta: {title: '进行中活动', isTab: true}},
		{path: '/signIn', component: _import('eventManagement/signIn'), name: 'signIn', meta: {title: '签到列表', isTab: true}},
		{path: '/VideoList', component: _import('orderCenter/VideoList'), name: 'VideoList', meta: {title: '视频列表', isTab: true}},
		// 
		{path: '/autonym', component: _import('autonym/autonym'), name: 'autonym', meta: {title: '实名认证', isTab: true}},
		{ path: '/timedGiftCoupon', component: _import('coupon/timedGiftCoupon'), name: 'timedGiftCoupon', meta: { title: '优惠券活动',isTab: true} },
		{path: '/activityType', component: _import('eventManagement/activityType'), name: 'activityType', meta: {title: '活动类型', isTab: true}},
		


	],
	beforeEnter (to, from, next) {
		let token = Vue.cookie.get('token')
		if (!token || !/\S/.test(token)) {
			clearLoginInfo()
			next({name: 'login'})
		}
		next()
	}
}

const router = new Router({
	mode: 'history', //  hash
	scrollBehavior: () => ({y: 0}),
	isAddDynamicMenuRoutes: false, // 是否已经添加动态(菜单)路由
	routes: globalRoutes.concat(mainRoutes)
})

router.beforeEach((to, from, next) => {
	let userId = Vue.cookie.get('userId')
	// 添加动态(菜单)路由
	// 1. 已经添加 or 全局路由, 直接访问
	// 2. 获取菜单列表, 添加并保存本地存储
	if (userId==''||router.options.isAddDynamicMenuRoutes || fnCurrentRouteType(to, globalRoutes) === 'global') {
		next()
	} else {
		http({
			url: http.adornUrl('/sys/menu/nav'),
			method: 'get',
			params: http.adornParams()
		}).then(({data}) => {
			if (data && data.code === 0) {
				fnAddDynamicMenuRoutes(data.menuList)
				router.options.isAddDynamicMenuRoutes = true
				sessionStorage.setItem('menuList', JSON.stringify(data.menuList || '[]'))
				sessionStorage.setItem('permissions', JSON.stringify(data.permissions || '[]'))
				next({...to, replace: true})
			} else {
				sessionStorage.setItem('menuList', '[]')
				sessionStorage.setItem('permissions', '[]')
				next()
			}
		}).catch((e) => {
			console.log(`%c${e} 请求菜单列表和权限失败，跳转至登录页！！`, 'color:blue')
			router.push({name: 'login'})
		})
	}
})

/**
 * 判断当前路由类型, global: 全局路由, main: 主入口路由
 * @param {*} route 当前路由
 */
function fnCurrentRouteType (route, globalRoutes = []) {
	var temp = []
	for (var i = 0; i < globalRoutes.length; i++) {
		if (route.path === globalRoutes[i].path) {
			return 'global'
		} else if (globalRoutes[i].children && globalRoutes[i].children.length >= 1) {
			temp = temp.concat(globalRoutes[i].children)
		}
	}
	return temp.length >= 1 ? fnCurrentRouteType(route, temp) : 'main'
}

/**
 * 添加动态(菜单)路由
 * @param {*} menuList 菜单列表
 * @param {*} routes 递归创建的动态(菜单)路由
 */
function fnAddDynamicMenuRoutes (menuList = [], routes = []) {
	var temp = []
	for (var i = 0; i < menuList.length; i++) {
		if (menuList[i].list && menuList[i].list.length >= 1) {
			temp = temp.concat(menuList[i].list)
		} else if (menuList[i].url && /\S/.test(menuList[i].url)) {
			menuList[i].url = menuList[i].url.replace(/^\//, '')
			var route = {
				path: menuList[i].url.replace('/', '-'),
				component: null,
				name: menuList[i].url.replace('/', '-'),
				meta: {
					menuId: menuList[i].menuId,
					title: menuList[i].name,
					isDynamic: true,
					isTab: true,
					iframeUrl: ''
				}
			}
			// url以http[s]://开头, 通过iframe展示
			if (isURL(menuList[i].url)) {
				route['path'] = `i-${menuList[i].menuId}`
				route['name'] = `i-${menuList[i].menuId}`
				route['meta']['iframeUrl'] = menuList[i].url
			} else {
				try {
					route['component'] = _import(`modules/${menuList[i].url}`) || null
				} catch (e) {
				}
			}
			routes.push(route)
		}
	}
	if (temp.length >= 1) {
		fnAddDynamicMenuRoutes(temp, routes)
	} else {
		mainRoutes.name = 'main-dynamic'
		mainRoutes.children = routes
		router.addRoutes([
			mainRoutes,
			{path: '*', redirect: {name: '404'}}
		])
		sessionStorage.setItem('dynamicMenuRoutes', JSON.stringify(mainRoutes.children || '[]'))
		console.log('\n')
		console.log('%c!<-------------------- 动态(菜单)路由 s -------------------->', 'color:blue')
		console.log(mainRoutes.children)
		console.log('%c!<-------------------- 动态(菜单)路由 e -------------------->', 'color:blue')
	}
}

export default router
