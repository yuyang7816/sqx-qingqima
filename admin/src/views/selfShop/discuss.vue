<template>
  <div class="discuss-page">
    <div class="nf-page-hero">
      <span class="nf-page-badge">自营商城</span>
      <h1 class="discuss-page__title">商品评论</h1>
      <p class="discuss-page__desc">查看与管理商品评价，支持按评价状态筛选、回复与删除</p>
    </div>

    <div class="nf-filter-card">
      <div class="discuss-page__filter-header">筛选条件</div>
      <div class="discuss-page__filter-body">
        <div class="discuss-page__filter-item">
          <span class="discuss-page__filter-label">评价状态</span>
          <el-select
            class="discuss-page__filter-select"
            v-model="scoreType"
            placeholder="请选择评价状态"
            @change="select(scoreType)"
          >
            <el-option
              v-for="item in scoreTypes"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            ></el-option>
          </el-select>
        </div>
        <div class="discuss-page__filter-actions">
          <el-button size="small" type="primary" icon="document" @click="prev">返回上一页</el-button>
          <el-button size="small" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
        </div>
      </div>
    </div>

    <div class="nf-table-card discuss-page__table-card">
      <el-table v-loading="tableDataLoading" :data="tableData" stripe>
        <el-table-column prop="id" label="编号" width="80"></el-table-column>
        <el-table-column prop="userName" label="昵称">
          <template slot-scope="scope">
            <div v-if="scope.row.user_info">
              <span
                class="discuss-page__link"
                @click="updates(scope.row)"
              >{{ scope.row.user_info.nickname ? scope.row.user_info.nickname : '未绑定' }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="userHeader" label="头像">
          <template slot-scope="scope">
            <div v-if="scope.row.user_info">
              <img
                class="discuss-page__avatar"
                :src="scope.row.user_info.avatar"
                alt=""
              >
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="user_massages" label="评论内容" width="180"></el-table-column>
        <el-table-column label="评论图片" width="150">
          <template slot-scope="scope">
            <div v-if="scope.row.user_images == null || scope.row.user_images == ''">
              暂无图片
            </div>
            <div v-else-if="scope.row.user_images.includes(',')" class="discuss-page__img-list">
              <div
                v-for="(item, index) in scope.row.user_images.split(',')"
                :key="index"
                class="discuss-page__img-wrap"
              >
                <el-popover placement="top-start" title="" trigger="hover">
                  <img class="discuss-page__img-thumb" :src="item" alt="" slot="reference">
                  <img class="discuss-page__img-preview" :src="item" alt="">
                </el-popover>
              </div>
            </div>
            <div v-else>
              <el-popover placement="top-start" title="" trigger="hover">
                <img
                  class="discuss-page__img-thumb"
                  :src="scope.row.user_images"
                  alt=""
                  slot="reference"
                >
                <img class="discuss-page__img-preview" :src="scope.row.user_images" alt="">
              </el-popover>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="score" label="评分">
          <template slot-scope="scope">
            <span>{{ scope.row.star ? scope.row.star : '暂无评分' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="ping_status" label="评价状态">
          <template slot-scope="scope">
            <span>{{ scope.row.ping_status }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="reply" label="回复内容" width="180">
          <template slot-scope="scope">
            <span>{{ scope.row.huifu ? scope.row.huifu : '未回复' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="createtime" label="创建时间" width="180"></el-table-column>
        <el-table-column fixed="right" label="操作" width="150">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="danger"
              :disabled="!isAuth('brandShop:delete')"
              @click="deletes(scope.row)"
            >删除</el-button>
            <el-button
              size="mini"
              type="primary"
              :disabled="!isAuth('brandShop:delete')"
              @click="replyClick(scope.row)"
            >回复</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 回复 -->
    <el-dialog title="回复" :visible.sync="dialogFormVisible" center>
      <el-form :model="form">
        <el-form-item label="回复内容：" :label-width="formLabelWidth">
          <el-input
            v-model="form.reply"
            type="textarea"
            :rows="4"
            style="width:65%;"
            placeholder="请输入回复内容"
          ></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        size: 10,
        page: 1,
        goodsId: '',
        form: {
          commentId: '',
          reply: ''
        },
        scoreType: 0,
        scoreTypes: [{
            value: 0,
            label: '全部'
          },
          {
            value: 1,
            label: '好评'
          },
          {
            value: 2,
            label: '中评'
          },
          {
            value: 3,
            label: '差评'
          }
        ],
        formLabelWidth: '200px',
        tableDataLoading: false,
        dialogFormVisible: false,
        tableData: [],
      }
    },
    methods: {
      // 返回上一级
      prev() {
        this.$router.back()
      },
      handleSizeChange(val) {
        this.size = val;
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val;
        this.dataSelect()
      },
      // 刷新
      refresh() {
        this.dataSelect()
      },
      //搜索
      select() {
        this.dataSelect()
      },
      // 回复
      replyClick(row) {
        this.dialogFormVisible = true
        this.form.reply = row.reply
        this.form.commentId = row.id
      },
      replyNoticeTo() {
        this.$http({
          url: this.$http.adornUrl2('/admin/storegoods/store_chick_huifu'),
          method: 'get',
          params: this.$http.adornParams({
            'huifu_id': this.form.commentId,
            'huifu_content': this.form.reply,
          })
        }).then(({
          data
        }) => {
          this.$message({
            message: '回复成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.dataSelect()
            }
          })
          this.dialogFormVisible = false
        })
      },
      // 删除评论
      deletes(row) {
        this.$confirm(`确定删除此条信息?`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$http({
            url: this.$http.adornUrl2('/admin/storegoods/store_del_evaluate'),
            method: 'get',
            params: this.$http.adornParams({
              'huifu_id': row.id
            })
          }).then(({
            data
          }) => {
            if (data.code == 0) {
              this.$message({
                message: '删除成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.dataSelect()
                }
              })
            }
          })
        }).catch(() => {})
      },
      // 获取地址数据
      dataSelect() {
        let goodsId = this.$route.query.goodsId
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl2('/admin/goods/goods_evaluate'),
          method: 'post',
          params: this.$http.adornParams({
            'goods_id': goodsId,
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.tableData = returnData
        })
      },
      // 详情跳转
      updates(row) {
        this.$router.push({
          path: '/userDetail',
          query: {
            userId: row.userId
          }
        })
      },
    },
    activated() {
      this.dataSelect()
    }
  };
</script>

<style scoped>
.discuss-page {
  overflow-x: hidden;
}

.discuss-page__title {
  margin: 8px 0 4px;
  font-size: 18px;
  font-weight: 600;
  color: var(--nf-text-primary, #1a2433);
  line-height: 1.4;
}

.discuss-page__desc {
  margin: 0;
  font-size: 13px;
  color: var(--nf-text-sub, #909399);
  line-height: 1.5;
}

.discuss-page__filter-header {
  margin-bottom: 12px;
  padding-bottom: 8px;
  font-size: 14px;
  font-weight: 500;
  color: var(--nf-text-primary, #1a2433);
  border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.discuss-page__filter-body {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px 16px;
}

.discuss-page__filter-item {
  display: inline-flex;
  align-items: center;
  gap: 8px;
}

.discuss-page__filter-label {
  font-size: 13px;
  color: var(--nf-text-regular, #303133);
  white-space: nowrap;
}

.discuss-page__filter-select {
  width: 150px;
}

.discuss-page__filter-actions {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  margin-left: auto;
}

.discuss-page__table-card {
  margin-bottom: 0;
}

.discuss-page__link {
  color: var(--nf-brand, #ff3530);
  cursor: pointer;
}

.discuss-page__link:hover {
  color: var(--nf-brand-deep, #fc0600);
}

.discuss-page__avatar {
  width: 60px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
}

.discuss-page__img-list {
  display: flex;
  flex-wrap: wrap;
}

.discuss-page__img-wrap {
  margin: 2px;
}

.discuss-page__img-thumb {
  width: 50px;
  height: 50px;
  object-fit: cover;
  border-radius: 4px;
}

.discuss-page__img-preview {
  width: 200px;
  height: 200px;
  object-fit: cover;
}

.discuss-page >>> .el-table th {
  background: #f7f8fa !important;
  color: var(--nf-text-regular, #303133);
  font-weight: 500;
}

.discuss-page >>> .el-table td,
.discuss-page >>> .el-table th.is-leaf {
  border-bottom-color: var(--nf-border, #e8eaed);
}

.discuss-page >>> .el-table::before {
  background-color: var(--nf-border, #e8eaed);
}

.discuss-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
  background: #fafbfc;
}

.discuss-page >>> .el-input__inner:focus,
.discuss-page >>> .el-textarea__inner:focus {
  border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
  .discuss-page__filter-body {
    flex-direction: column;
    align-items: stretch;
  }

  .discuss-page__filter-item {
    width: 100%;
  }

  .discuss-page__filter-select {
    flex: 1;
    width: auto;
    min-width: 0;
  }

  .discuss-page__filter-actions {
    margin-left: 0;
    justify-content: flex-end;
  }
}
</style>
