<template>
	<el-submenu v-if="menu.list && menu.list.length >= 1" :index="menu.menuId + ''"
		:popper-class="'site-sidebar--' + sidebarLayoutSkin + '-popper'">
		<template slot="title">
			<icon-svg :name="menu.icon || ''" class="site-sidebar__menu-icon"></icon-svg>
			<span>{{ menu.name }}</span>
		</template>
		<sub-menu v-for="item in menu.list" :key="item.menuId" :menu="item" :dynamicMenuRoutes="dynamicMenuRoutes">
		</sub-menu>
	</el-submenu>
	<el-menu-item v-else :index="menu.menuId + ''" @click="gotoRouteHandle(menu)">
		<template v-if="menu.menuId==387&&chatNumBm!=0">
			<el-badge class="site-sidebar__badge" :value="chatNumBm">
				<icon-svg :name="menu.icon || ''" class="site-sidebar__menu-icon"></icon-svg>
			</el-badge>
			<span slot="title">{{ menu.name }}</span>
		</template>
		<template v-else-if="menu.menuId==389&&chatNumJz!=0">
			<el-badge class="site-sidebar__badge" :value="chatNumJz">
				<icon-svg :name="menu.icon || ''" class="site-sidebar__menu-icon"></icon-svg>
			</el-badge>
			<span slot="title">{{ menu.name }}</span>
		</template>
		<template v-else-if="menu.menuId==391&&chatNumXyz!=0">
			<el-badge class="site-sidebar__badge" :value="chatNumXyz">
				<icon-svg :name="menu.icon || ''" class="site-sidebar__menu-icon"></icon-svg>
			</el-badge>
			<span slot="title">{{ menu.name }}</span>
		</template>
		<template v-else-if="menu.menuId==178&&chatNumDsh!=0">
			<el-badge class="site-sidebar__badge" :value="chatNumDsh">
				<icon-svg :name="menu.icon || ''" class="site-sidebar__menu-icon"></icon-svg>
			</el-badge>
			<span slot="title">{{ menu.name }}</span>
		</template>
		<template v-else>
			<icon-svg :name="menu.icon || ''" class="site-sidebar__menu-icon"></icon-svg>
			<span slot="title">{{ menu.name }}</span>
		</template>
	</el-menu-item>
</template>

<script>
	import SubMenu from './main-sidebar-sub-menu'
	export default {
		name: 'sub-menu',
		data(){
			return {
				chatNumBm:0,
				chatNumJz:0,
				chatNumXyz:0,
				chatNumDsh:0,
			}
		},
		props: {
			menu: {
				type: Object,
				required: true
			},
			dynamicMenuRoutes: {
				type: Array,
				required: true
			}
		},
		components: {
			SubMenu
		},
		computed: {
			sidebarLayoutSkin: {
				get() {
					return this.$store.state.common.sidebarLayoutSkin
				}
			}
		},
		methods: {
			gotoRouteHandle(menu) {
				var route = this.dynamicMenuRoutes.filter(item => item.meta.menuId === menu.menuId)
				if (route.length >= 1) {
					this.$router.push({
						name: route[0].name
					})
				}
			}
		},
		mounted() {
			setInterval(() => {
				if(this.$cookie.get('numberBm')){
					this.chatNumBm = this.$cookie.get('numberBm')
				}
				if(this.$cookie.get('numberJz')){
					this.chatNumJz = this.$cookie.get('numberJz')
				}
				if(this.$cookie.get('numberXyz')){
					this.chatNumXyz = this.$cookie.get('numberXyz')
				}
				if(this.$cookie.get('numberDsh')){
					this.chatNumDsh = this.$cookie.get('numberDsh')
				}
			}, 1000)
		},
	}
</script>
<style scoped>
.site-sidebar__badge {
  display: inline-flex;
  vertical-align: middle;
  overflow: visible;
}
.site-sidebar__badge >>> .el-badge__content {
  z-index: 2;
}
</style>
