<template>
  <div class="not-found-page site-wrapper site-page--not-found">
    <div class="not-found-page__inner">
      <div class="nf-page-hero not-found-page__hero">
        <span class="nf-page-badge">异常页</span>
        <h1 class="not-found-page__hero-title">页面未找到</h1>
        <p class="not-found-page__hero-desc">您访问的地址可能已变更、删除或暂时不可用，请检查链接或返回继续操作</p>
      </div>

      <div class="nf-table-card not-found-page__card">
        <div class="not-found-page__code">404</div>
        <p class="not-found-page__desc">抱歉！您访问的页面<em>失联</em>啦 ...</p>
        <div class="not-found-page__actions">
          <el-button class="not-found-page__btn-back" @click="$router.go(-1)">返回上一页</el-button>
          <el-button type="primary" class="not-found-page__btn-home" @click="$router.push({ name: 'home' })">进入首页</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
  }
</script>

<style lang="scss" scoped>
  .not-found-page {
    position: absolute;
    top: 0;
    right: 0;
    bottom: 0;
    left: 0;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 16px;
    overflow-x: hidden;
    overflow-y: auto;
    background: var(--nf-page-bg, #f4f6fa);
  }

  .not-found-page__inner {
    width: 100%;
    max-width: 560px;
  }

  .not-found-page__hero {
    margin-bottom: 12px;
  }

  .not-found-page__hero-title {
    margin: 12px 0 8px;
    font-size: 22px;
    font-weight: 600;
    line-height: 1.35;
    color: var(--nf-text-primary, #1a2433);
  }

  .not-found-page__hero-desc {
    margin: 0;
    font-size: 14px;
    line-height: 1.6;
    color: #606266;
  }

  .not-found-page__card {
    margin-bottom: 0;
    text-align: center;
  }

  .not-found-page__code {
    margin: 8px 0 12px;
    font-size: 96px;
    font-weight: 600;
    line-height: 1;
    letter-spacing: -2px;
    color: var(--nf-brand, #ff3530);
    text-shadow: 0 4px 24px rgba(255, 53, 48, 0.18);
  }

  .not-found-page__desc {
    margin: 0 0 24px;
    font-size: 16px;
    line-height: 1.6;
    color: #606266;

    > em {
      font-style: normal;
      font-weight: 500;
      color: var(--nf-brand, #ff3530);
    }
  }

  .not-found-page__actions {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    justify-content: center;
    gap: 12px;
  }

  .not-found-page__btn-back {
    min-width: 120px;
    border-color: var(--nf-border, #e8eaed);
    color: var(--nf-text-primary, #1a2433);

    &:hover,
    &:focus {
      color: var(--nf-brand, #ff3530);
      border-color: var(--nf-brand, #ff3530);
      background: var(--nf-brand-lite, #ffe7e6);
    }
  }

  .not-found-page__btn-home {
    min-width: 120px;
  }

  @media (max-width: 768px) {
    .not-found-page {
      padding: 12px;
      align-items: flex-start;
      padding-top: 48px;
    }

    .not-found-page__hero-title {
      font-size: 18px;
    }

    .not-found-page__code {
      font-size: 72px;
    }

    .not-found-page__desc {
      font-size: 15px;
    }

    .not-found-page__actions {
      flex-direction: column;
      width: 100%;
    }

    .not-found-page__btn-back,
    .not-found-page__btn-home {
      width: 100%;
      margin-left: 0 !important;
    }
  }
</style>
