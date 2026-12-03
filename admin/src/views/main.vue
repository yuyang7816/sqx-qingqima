<template>
  <div
    class="site-wrapper nf-shell-root"
    :class="{ 'site-sidebar--fold': sidebarFold }"
    v-loading.fullscreen.lock="loading"
    element-loading-text="加载中..."
    element-loading-spinner="el-icon-loading"
    element-loading-background="rgba(244, 246, 250, 0.85)">
    <template v-if="!loading">
      <main-navbar />
      <main-sidebar />
      <button
        v-show="isMobile && !sidebarFold"
        type="button"
        class="nf-sidebar-mask"
        aria-label="关闭菜单"
        @click="sidebarFold = true"></button>
      <div
        class="site-content__wrapper nf-shell-content"
        :style="{ minHeight: documentClientHeight + 'px' }">
        <main-content v-if="!$store.state.common.contentIsNeedRefresh" />
      </div>
    </template>
  </div>
</template>

<script>
  import MainNavbar from './main-navbar'
  import MainSidebar from './main-sidebar'
  import MainContent from './main-content'
  export default {
    provide () {
      return {
        // 刷新
        refresh () {
          this.$store.commit('common/updateContentIsNeedRefresh', true)
          this.$nextTick(() => {
            this.$store.commit('common/updateContentIsNeedRefresh', false)
          })
        }
      }
    },
    data () {
      return {
        loading: true,
        isMobile: false
      }
    },
    components: {
      MainNavbar,
      MainSidebar,
      MainContent
    },
    computed: {
      documentClientHeight: {
        get () { return this.$store.state.common.documentClientHeight },
        set (val) { this.$store.commit('common/updateDocumentClientHeight', val) }
      },
      sidebarFold: {
        get () { return this.$store.state.common.sidebarFold },
        set (val) { this.$store.commit('common/updateSidebarFold', val) }
      },
      userId: {
        get () { return this.$store.state.user.id },
        set (val) { this.$store.commit('user/updateId', val) }
      },
      userName: {
        get () { return this.$store.state.user.name },
        set (val) { this.$store.commit('user/updateName', val) }
      }
    },
    watch: {
      $route () {
        if (window.innerWidth <= 992) {
          this.sidebarFold = true
        }
      }
    },
    created () {
      this.getUserInfo()
    },
    mounted () {
      this.resetDocumentClientHeight()
      this.syncMobileSidebar()
      window.addEventListener('resize', this.syncMobileSidebar)
    },
    beforeDestroy () {
      window.removeEventListener('resize', this.syncMobileSidebar)
    },
    methods: {
      syncMobileSidebar () {
        const mobile = window.innerWidth <= 992
        const enteredMobile = mobile && !this.isMobile
        this.isMobile = mobile
        if (enteredMobile) {
          this.sidebarFold = true
        }
      },
      // 重置窗口可视高度
      resetDocumentClientHeight () {
        this.documentClientHeight = document.documentElement['clientHeight']
        window.onresize = () => {
          this.documentClientHeight = document.documentElement['clientHeight']
        }
      },
      // 获取当前管理员信息
      getUserInfo () {
        this.$http({
          url: this.$http.adornUrl('/sys/user/info'),
          method: 'get',
          params: this.$http.adornParams()
        }).then(({data}) => {
          if (data && data.code === 0) {
            this.loading = false
            this.userId = data.user.userId
            this.userName = data.user.username
            this.$nextTick(() => this.syncMobileSidebar())
          }
        })
      }
    }
  }
</script>

<style lang="scss" scoped>
.nf-shell-root {
  position: relative;
  min-width: 1180px;
  overflow-x: hidden;
  background: var(--nf-page-bg, #f4f6fa);

  @media screen and (max-width: 992px) {
    min-width: 0;
    width: 100%;
  }
}

.nf-shell-content {
  position: relative;
  padding-top: var(--nf-navbar-height, 56px);
  margin-left: var(--nf-sidebar-width, 230px);
  background: var(--nf-page-bg, #f4f6fa);
  transition: margin-left 0.3s ease;

  @media screen and (max-width: 992px) {
    margin-left: 0;
  }
}

.site-sidebar--fold .nf-shell-content {
  margin-left: var(--nf-sidebar-fold-width, 64px);

  @media screen and (max-width: 992px) {
    margin-left: 0;
  }
}

::v-deep .el-loading-mask {
  background-color: rgba(244, 246, 250, 0.85);
}

::v-deep .el-loading-spinner {
  .el-loading-text {
    color: var(--nf-brand, #ff3530);
    font-size: 14px;
    margin-top: 8px;
  }

  .circular .path {
    stroke: var(--nf-brand, #ff3530);
  }

  i {
    color: var(--nf-brand, #ff3530);
    font-size: 32px;
  }
}
</style>
