<template>
  <div class="login-page site-wrapper site-page--login">
    <div class="login-page__bg" aria-hidden="true">
      <span class="login-page__orb login-page__orb--1"></span>
      <span class="login-page__orb login-page__orb--2"></span>
      <span class="login-page__orb login-page__orb--3"></span>
    </div>
    <div class="login-page__container">
      <div class="login-page__brand">
        <span class="login-page__badge">管理端</span>
        <h1 class="login-page__brand-title">{{ entryName }}</h1>
        <p class="login-page__brand-desc">安全、高效的管理后台，助力业务数字化运营</p>
        <ul class="login-page__features">
          <li class="login-page__feature">
            <i class="el-icon-check"></i>
            <span>统一权限与菜单管理</span>
          </li>
          <li class="login-page__feature">
            <i class="el-icon-check"></i>
            <span>业务数据实时掌控</span>
          </li>
          <li class="login-page__feature">
            <i class="el-icon-check"></i>
            <span>安全登录与验证码防护</span>
          </li>
        </ul>
        <div class="login-page__accent"></div>
      </div>
      <div class="login-page__form-wrap">
        <div class="login-card">
          <div class="login-card__bar"></div>
          <div class="login-card__header">
            <h2 class="login-card__title">欢迎登录</h2>
            <p class="login-card__subtitle">请输入您的账号信息</p>
          </div>
          <el-form
            class="login-form"
            :model="dataForm"
            :rules="dataRule"
            ref="dataForm"
            label-position="top"
            @keyup.enter.native="dataFormSubmit()"
            status-icon>
            <el-form-item prop="userName" label="账号">
              <el-input v-model="dataForm.userName" placeholder="请输入账号"></el-input>
            </el-form-item>
            <el-form-item prop="password" label="密码">
              <el-input v-model="dataForm.password" type="password" placeholder="请输入密码" show-password></el-input>
            </el-form-item>
            <el-form-item prop="captcha" label="验证码">
              <el-row :gutter="12">
                <el-col :span="14">
                  <el-input v-model="dataForm.captcha" placeholder="请输入验证码"></el-input>
                </el-col>
                <el-col :span="10" class="login-captcha">
                  <img :src="captchaPath" @click="getCaptcha()" alt="验证码" title="点击刷新验证码">
                </el-col>
              </el-row>
            </el-form-item>
            <el-form-item>
              <el-button class="login-btn-submit nf-login-submit" type="primary" @click="dataFormSubmit()">登录</el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
  import { getUUID } from '@/utils'
  import { entryName } from '@/utils/httpRequest'
  export default {
    data () {
      return {
        dataForm: {
          userName: '',
          password: '',
          uuid: '',
          captcha: ''
        },
        dataRule: {
          userName: [
            { required: true, message: '帐号不能为空', trigger: 'blur' }
          ],
          password: [
            { required: true, message: '密码不能为空', trigger: 'blur' }
          ],
          captcha: [
            { required: true, message: '验证码不能为空', trigger: 'blur' }
          ]
        },
        captchaPath: '',
        show: false,
        entryName: ''
      }
    },
    created () {
      this.entryName = entryName
      this.getCaptcha()
    },
    methods: {
      dataFormSubmit () {
        this.$refs['dataForm'].validate((valid) => {
          if (valid) {
            this.$http({
              url: this.$http.adornUrl('sys/login'),
              method: 'post',
              data: this.$http.adornData({
                'username': this.dataForm.userName,
                'password': this.dataForm.password,
                'uuid': this.dataForm.uuid,
                'captcha': this.dataForm.captcha
              })
            }).then(({data}) => {
              if (data && data.code === 0) {
                this.$cookie.set('token', data.token)
                this.getRouter()
              } else {
                this.getCaptcha()
                this.$message.error(data.msg)
              }
            })
          }
        })
      },
      getCaptcha () {
        this.dataForm.uuid = getUUID()
        this.captchaPath = this.$http.adornUrl(`captcha.jpg?uuid=${this.dataForm.uuid}`)
      },
      xianshi () {
        this.$http({
          url: this.$http.adornUrl('app/common/type/261'),
          method: 'get',
          data: this.$http.adornData({})
        }).then(({data}) => {
          if (data.code == 0) {
            if (data.data.value == '是') {
              this.show = true
            }
          }
        })
      },
      getRouter () {
        this.$http({
          url: this.$http.adornUrl(`sys/menu/nav`),
          method: 'get',
          params: this.$http.adornData()
        }).then(({ data }) => {
          if (data && data.code === 0) {
            sessionStorage.setItem('menuList', JSON.stringify(data.menuList || '[]'))
            sessionStorage.setItem('permissions', JSON.stringify(data.permissions || '[]'))
            this.$router.replace({ name: 'home' })
          } else {
            sessionStorage.setItem('menuList', '[]')
            sessionStorage.setItem('permissions', '[]')
          }
        })
      }
    }
  }
</script>

<style lang="scss">
  .login-page.site-page--login {
    --login-brand: #ff3530;
    --login-brand-deep: #e22a26;
    --login-brand-rgb: 255, 53, 48;
    position: fixed;
    inset: 0;
    overflow: hidden;
    background: #f5e8e7;
  }

  .login-page__bg {
    position: absolute;
    inset: 0;
    z-index: 0;
    background:
      linear-gradient(160deg, rgba(var(--login-brand-rgb), 0.13) 0%, transparent 40%),
      linear-gradient(320deg, rgba(var(--login-brand-rgb), 0.09) 0%, #f5e8e7 48%, #faf3f2 100%);
    overflow: hidden;
  }

  .login-page__orb {
    position: absolute;
    border-radius: 50%;
    pointer-events: none;
    filter: blur(2px);
  }

  .login-page__orb--1 {
    width: 460px;
    height: 460px;
    top: -140px;
    right: -100px;
    background: radial-gradient(circle, rgba(var(--login-brand-rgb), 0.22) 0%, rgba(var(--login-brand-rgb), 0) 68%);
  }

  .login-page__orb--2 {
    width: 340px;
    height: 340px;
    bottom: -100px;
    left: -80px;
    background: radial-gradient(circle, rgba(var(--login-brand-rgb), 0.11) 0%, rgba(var(--login-brand-rgb), 0) 70%);
  }

  .login-page__orb--3 {
    width: 220px;
    height: 220px;
    top: 42%;
    left: 38%;
    background: radial-gradient(circle, rgba(var(--login-brand-rgb), 0.11) 0%, transparent 70%);
  }

  .login-page__container {
    position: relative;
    z-index: 1;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 72px;
    min-height: 100vh;
    max-width: 1080px;
    margin: 0 auto;
    padding: 48px 32px;
  }

  .login-page__brand {
    flex: 1;
    max-width: 440px;
    min-width: 0;
  }

  .login-page__badge {
    display: inline-block;
    padding: 5px 12px;
    margin-bottom: 20px;
    font-size: 12px;
    font-weight: 600;
    letter-spacing: 0.5px;
    color: #fff;
    background: var(--login-brand);
    border-radius: 4px;
    line-height: 1.4;
  }

  .login-page__brand-title {
    margin: 0 0 14px;
    font-size: 32px;
    font-weight: 700;
    line-height: 1.25;
    color: var(--login-brand-deep);
  }

  .login-page__brand-desc {
    margin: 0 0 28px;
    font-size: 15px;
    line-height: 1.7;
    color: #8a94a6;
  }

  .login-page__features {
    list-style: none;
    margin: 0;
    padding: 0;
  }

  .login-page__feature {
    display: flex;
    align-items: center;
    gap: 12px;
    font-size: 14px;
    color: #5c667a;
    line-height: 1.5;

    + .login-page__feature {
      margin-top: 14px;
    }

    i {
      flex-shrink: 0;
      width: 22px;
      height: 22px;
      border-radius: 50%;
      background: var(--login-brand);
      color: #fff;
      font-size: 12px;
      font-weight: 700;
      display: inline-flex;
      align-items: center;
      justify-content: center;
    }
  }

  .login-page__accent {
    width: 48px;
    height: 4px;
    margin-top: 28px;
    border-radius: 2px;
    background: var(--login-brand);
  }

  .login-page__form-wrap {
    flex-shrink: 0;
    width: 400px;
  }

  .login-card {
    position: relative;
    background: #fff;
    border-radius: 10px;
    padding: 36px 32px 28px;
    box-shadow:
      0 1px 2px rgba(15, 23, 42, 0.04),
      0 12px 36px rgba(15, 23, 42, 0.08);
    border: 1px solid rgba(232, 234, 237, 0.9);
    overflow: hidden;
  }

  .login-card__bar {
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    height: 4px;
    background: var(--login-brand);
  }

  .login-card__header {
    margin-bottom: 22px;
  }

  .login-card__title {
    margin: 0 0 6px;
    font-size: 22px;
    font-weight: 700;
    color: var(--login-brand-deep);
  }

  .login-card__subtitle {
    margin: 0;
    font-size: 13px;
    color: #909399;
  }

  .login-page .login-form {
    .el-form-item {
      margin-bottom: 18px;
    }

    .el-form-item:last-child {
      margin-bottom: 0;
    }

    .el-form-item__label {
      line-height: 1.2;
      padding: 0 0 8px;
      font-size: 13px;
      font-weight: 500;
      color: #303133;
    }

    .el-input__inner {
      height: 42px;
      line-height: 42px;
      border-radius: 6px;
      border-color: #e4e7ed;
      transition: border-color 0.2s, box-shadow 0.2s;

      &:focus {
        border-color: var(--login-brand);
        box-shadow: 0 0 0 2px rgba(var(--login-brand-rgb), 0.14);
      }
    }
  }

  .login-captcha {
    overflow: hidden;

    > img {
      display: block;
      width: 100%;
      height: 42px;
      object-fit: cover;
      border-radius: 6px;
      cursor: pointer;
      border: 1px solid #e4e7ed;
      transition: border-color 0.2s, opacity 0.2s;

      &:hover {
        border-color: var(--login-brand);
        opacity: 0.9;
      }
    }
  }

  .login-btn-submit {
    width: 100%;
    height: 44px;
    margin-top: 6px;
    font-size: 15px;
    font-weight: 600;
    border-radius: 6px;
    letter-spacing: 2px;
    border: none;
    background: var(--login-brand) !important;

    &:hover,
    &:focus {
      background: var(--login-brand-deep) !important;
    }
  }

  @media (max-width: 900px) {
    .login-page__container {
      flex-direction: column;
      gap: 28px;
      padding: 32px 16px;
      justify-content: center;
    }

    .login-page__brand {
      max-width: 400px;
      width: 100%;
      text-align: center;
    }

    .login-page__features {
      display: inline-block;
      text-align: left;
    }

    .login-page__accent {
      margin-left: auto;
      margin-right: auto;
    }

    .login-page__form-wrap {
      width: 100%;
      max-width: 400px;
    }

    .login-page__brand-title {
      font-size: 26px;
    }
  }
</style>
