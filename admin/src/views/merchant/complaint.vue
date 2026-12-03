<template>
  <div class="complaint-page">
    <div class="nf-page-hero">
      <span class="nf-page-badge">商家管理</span>
      <h1 class="complaint-page__title">投诉管理</h1>
      <p class="complaint-page__desc">查看与处理店铺投诉，支持按店铺名称与状态筛选</p>
    </div>

    <div class="nf-filter-card">
      <div class="complaint-page__filter-header">筛选条件</div>
      <div class="complaint-page__filter-body">
        <div class="complaint-page__filter-item">
          <span class="complaint-page__filter-label">店铺名称</span>
          <el-input
            class="complaint-page__filter-input"
            @keydown.enter.native="select"
            clearable
            placeholder="请输入店铺名称"
            v-model="storeName"
          ></el-input>
        </div>
        <div class="complaint-page__filter-item">
          <span class="complaint-page__filter-label">状态</span>
          <el-select
            class="complaint-page__filter-select"
            v-model="status"
            placeholder="请选择店铺类型"
            @change="selectTrigger(status)"
          >
            <el-option
              v-for="item in statusnum"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            ></el-option>
          </el-select>
        </div>
        <div class="complaint-page__filter-actions">
          <el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
          <el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
        </div>
      </div>
    </div>

    <div class="nf-table-card complaint-page__table-card">
      <el-table v-loading="tableDataLoading" :data="tableData.data" stripe>
        <el-table-column fixed prop="id" label="id" width="80">
        </el-table-column>
        <el-table-column prop="store_name" label="店铺名称" width="120">
        </el-table-column>
        <el-table-column prop="nick_name" label="用户昵称">
          <template slot-scope="scope">
            <span>{{ scope.row.nick_name ? scope.row.nick_name : '无' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="手机号">
        </el-table-column>
        <el-table-column prop="img" label="投诉图片">
          <template slot-scope="scope">
            <div v-if="scope.row.img == null || scope.row.img == ''">
              暂无图片
            </div>
            <div v-else-if="scope.row.img.includes(',')" class="complaint-page__img-list">
              <div v-for="item in scope.row.img.split(',')" :key="item" class="complaint-page__img-wrap">
                <el-popover placement="top-start" title="" trigger="hover">
                  <img class="complaint-page__img-thumb" :src="item" alt="" slot="reference">
                  <img class="complaint-page__img-preview" :src="item" alt="">
                </el-popover>
              </div>
            </div>
            <div v-else>
              <el-popover placement="top-start" title="" trigger="hover">
                <img class="complaint-page__img-thumb" :src="scope.row.img" alt="" slot="reference">
                <img class="complaint-page__img-preview" :src="scope.row.img" alt="">
              </el-popover>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="content" label="投诉内容">
          <template slot-scope="scope">
            <span>{{ scope.row.content }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="refund_reason" label="驳回原因">
          <template slot-scope="scope">
            <span>{{ scope.row.refund_reason ? scope.row.refund_reason : '未驳回' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <span class="complaint-page__status-pending" v-if="scope.row.status == 1">待处理</span>
            <span v-if="scope.row.status == 2">投诉驳回</span>
            <span v-if="scope.row.status == 3">商家处理中</span>
            <span v-if="scope.row.status == 4">商家已处理</span>
            <span v-if="scope.row.status == 5">总后台已处理</span>
          </template>
        </el-table-column>
        <el-table-column prop="create_time" label="创建时间" width="160">
        </el-table-column>
        <el-table-column label="操作" width="100" fixed="right">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              :disabled="!isAuth('complaint:dispose')"
              v-if="scope.row.status == 1 || scope.row.status == 4"
              @click="merchLook(scope.row)"
            >处理</el-button>
            <el-button v-else size="mini" type="primary" disabled>处理</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="complaint-page__pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :page-sizes="[10, 20, 30, 50, 100]"
          :page-size="size"
          :current-page="page"
          layout="total,sizes, prev, pager, next"
          :total="tableData.total"
        ></el-pagination>
      </div>
    </div>

    <!-- 处理投诉 -->
    <el-dialog title="处理投诉" :visible.sync="dialogFormVisible" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">状态：</span>
        <el-radio-group v-model="status" @change="rejectChange">
          <el-radio :label="2">投诉驳回</el-radio>
          <el-radio :label="3">商家去处理</el-radio>
        </el-radio-group>
      </div>
      <div style="margin-bottom: 10px;" v-if="isshow">
        <span style="width: 200px;display: inline-block;text-align: right;position: relative;top: -65px;">驳回原因：</span>
        <el-input style="width:50%;" type="textarea" :rows="4" v-model="refundReason" placeholder="请输入驳回原因"></el-input>
      </div>
      <div style="margin-bottom: 10px;" v-if="!isshow">
        <span style="width: 200px;display: inline-block;text-align: right;">商家处理：</span>
        <span>发送给商家处理</span>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
    <!-- 处理投诉 -->
    <el-dialog title="处理投诉" :visible.sync="dialogFormVisible1" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">状态：</span>
        <el-radio-group v-model="status">
          <el-radio :label="3">继续处理</el-radio>
          <el-radio :label="5">审核通过</el-radio>
        </el-radio-group>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible1 = false">取 消</el-button>
        <el-button type="primary" @click="releasNoticeTo2()">确 定</el-button>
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
        id: '',
        storeName: '',
        isshow: false,
        status: 0,
        refundReason: '',
        statusnum: [{
            value: 0,
            label: '全部'
          },
          {
            value: 1,
            label: '待处理'
          }, {
            value: 2,
            label: '投诉驳回'
          }, {
            value: 3,
            label: '商家处理中'
          }, {
            value: 4,
            label: '商家已处理'
          },
          {
            value: 5,
            label: '总后台已处理'
          }
        ],
        formLabelWidth: '200px',
        tableDataLoading: true,
        dialogFormVisible: false,
        dialogFormVisible1: false,
        tableData: [],
      }
    },
    methods: {
      // 驳回
      rejectChange(val) {
        if (val == 2) {
          this.isshow = true
        } else {
          this.isshow = false
        }
      },
      handleSizeChange(val) {
        this.size = val
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val
        this.dataSelect()
      },
      // select自动选择
      selectTrigger() {
        this.dataSelect()
      },
      // 查询
      select() {
        this.dataSelect()
      },
      // 重置
      cleans() {
        this.status = 0
        this.storeName = ''
        this.dataSelect()
      },
      // 处理
      merchLook(row) {
        if (row.status == 1) {
          this.status = 2
          this.isshow = true
          this.dialogFormVisible = true
          this.id = row.id
        } else {
          this.status = 3
          this.dialogFormVisible1 = true
          this.id = row.id
        }
      },
      // 处理
      releasNoticeTo() {
        if (this.status == 2) {
          if (this.refundReason == '') {
            this.$message({
              message: '请输入驳回原因',
              type: 'error',
              duration: 1500
            })
            return
          }
          this.$http({
            url: this.$http.adornUrl2('/admin/storecomplain/admin_complain'),
            method: 'get',
            params: this.$http.adornParams({
              'complain_id': this.id,
              'content': this.refundReason,
              'status': this.status
            })
          }).then(({
            data
          }) => {
            if (data.code == 0) {
              this.$message({
                message: '处理成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.dialogFormVisible = false
                  this.status = 0
                  this.dataSelect()
                }
              })
            }
          })
        } else {
          this.$http({
            url: this.$http.adornUrl2('/admin/storecomplain/admin_complain'),
            method: 'get',
            params: this.$http.adornParams({
              'complain_id': this.id,
              'content': this.refundReason || '',
              'status': this.status
            })
          }).then(({
            data
          }) => {
            if (data.code == 0) {
              this.$message({
                message: '处理成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.dialogFormVisible = false
                  this.status = 0
                  this.dataSelect()
                }
              })
            }
          })
        }

      },
      // 处理
      releasNoticeTo2() {
        this.$http({
          url: this.$http.adornUrl2('/admin/storecomplain/admin_complain'),
          method: 'get',
          params: this.$http.adornParams({
            'complain_id': this.id,
            'content': this.refundReason || '',
            'status': this.status
          })
        }).then(({
          data
        }) => {
          if (data.code == 0) {
            this.$message({
              message: '处理成功',
              type: 'success',
              duration: 1500,
              onClose: () => {
                this.dialogFormVisible1 = false
                this.status = 0
                this.dataSelect()
              }
            })
          }
        })
      },
      // 获取数据列表
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl2('/admin/storecomplain/store_complain_list'),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.page,
            'num': this.size,
            'search_name': this.storeName,
            'search_status': this.status
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data
          this.tableData = returnData
        })
      }
    },
    mounted() {
      this.dataSelect()
    }
  }
</script>

<style scoped>
.complaint-page {
  overflow-x: hidden;
}

.complaint-page__title {
  margin: 8px 0 4px;
  font-size: 18px;
  font-weight: 600;
  color: var(--nf-text-primary, #1a2433);
  line-height: 1.4;
}

.complaint-page__desc {
  margin: 0;
  font-size: 13px;
  color: var(--nf-text-sub, #909399);
  line-height: 1.5;
}

.complaint-page__filter-header {
  margin-bottom: 12px;
  padding-bottom: 8px;
  font-size: 14px;
  font-weight: 500;
  color: var(--nf-text-primary, #1a2433);
  border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.complaint-page__filter-body {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px 16px;
}

.complaint-page__filter-item {
  display: inline-flex;
  align-items: center;
  gap: 8px;
}

.complaint-page__filter-label {
  font-size: 13px;
  color: var(--nf-text-regular, #303133);
  white-space: nowrap;
}

.complaint-page__filter-input {
  width: 160px;
}

.complaint-page__filter-select {
  width: 150px;
}

.complaint-page__filter-actions {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  margin-left: auto;
}

.complaint-page__table-card {
  margin-bottom: 0;
}

.complaint-page__pagination {
  margin-top: 16px;
  padding-top: 12px;
  text-align: center;
  border-top: 1px solid var(--nf-border, #e8eaed);
}

.complaint-page__status-pending {
  color: var(--nf-brand, #ff3530);
}

.complaint-page__img-list {
  display: flex;
  flex-wrap: wrap;
}

.complaint-page__img-wrap {
  margin: 2px;
}

.complaint-page__img-thumb {
  width: 50px;
  height: 50px;
  object-fit: cover;
  border-radius: 4px;
}

.complaint-page__img-preview {
  width: 200px;
  height: 200px;
  object-fit: cover;
}

.complaint-page >>> .el-table th {
  background: #f7f8fa !important;
  color: var(--nf-text-regular, #303133);
  font-weight: 500;
}

.complaint-page >>> .el-table td,
.complaint-page >>> .el-table th.is-leaf {
  border-bottom-color: var(--nf-border, #e8eaed);
}

.complaint-page >>> .el-table::before {
  background-color: var(--nf-border, #e8eaed);
}

.complaint-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
  background: #fafbfc;
}

.complaint-page >>> .el-input__inner:focus,
.complaint-page >>> .el-textarea__inner:focus {
  border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
  .complaint-page__filter-body {
    flex-direction: column;
    align-items: stretch;
  }

  .complaint-page__filter-item {
    width: 100%;
  }

  .complaint-page__filter-input,
  .complaint-page__filter-select {
    flex: 1;
    width: auto;
    min-width: 0;
  }

  .complaint-page__filter-actions {
    margin-left: 0;
    justify-content: flex-end;
  }
}
</style>
