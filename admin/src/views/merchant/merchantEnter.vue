<template>
  <div class="merchant-enter-page">
    <div class="nf-page-hero">
      <span class="nf-page-badge">商家管理</span>
      <h1 class="merchant-enter-page__title">入驻申请</h1>
      <p class="merchant-enter-page__desc">查看商家入驻申请记录，支持按负责人手机号与姓名筛选查询</p>
    </div>

    <div class="nf-filter-card">
      <div class="merchant-enter-page__filter-header">筛选条件</div>
      <div class="merchant-enter-page__filter-body">
        <div class="merchant-enter-page__filter-item">
          <span class="merchant-enter-page__filter-label">负责人手机号</span>
          <el-input
            class="merchant-enter-page__filter-input"
            @keydown.enter.native="select"
            clearable
            placeholder="请输入负责人手机号"
            v-model="legalPhone"
          ></el-input>
        </div>
        <div class="merchant-enter-page__filter-item">
          <span class="merchant-enter-page__filter-label">负责人姓名</span>
          <el-input
            class="merchant-enter-page__filter-input"
            @keydown.enter.native="select"
            clearable
            placeholder="负责人姓名筛选"
            v-model="storeName"
          ></el-input>
        </div>
        <div class="merchant-enter-page__filter-actions">
          <el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
          <el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
        </div>
      </div>
    </div>

    <div class="merchant-enter-page__tabs">
      <el-tabs v-model="activeName" @tab-click="handleClick">
        <el-tab-pane label="入驻列表" name="first">
          <div class="nf-table-card merchant-enter-page__table-card">
            <el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
              <el-table-column prop="applyId" label="编号" width="80"></el-table-column>
              <el-table-column prop="applyName" label="负责人姓名"></el-table-column>
              <el-table-column prop="applyPhone" label="负责人手机号"></el-table-column>
              <el-table-column prop="shopAddressDetails" label="店铺地址"></el-table-column>
              <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
            </el-table>
            <div class="merchant-enter-page__pagination">
              <el-pagination
                @size-change="handleSizeChange"
                @current-change="handleCurrentChange"
                :page-sizes="[10, 20, 30, 50, 100]"
                :page-size="size"
                :current-page="page"
                layout="total,sizes, prev, pager, next"
                :total="tableData.totalCount"
              ></el-pagination>
            </div>
          </div>
        </el-tab-pane>
      </el-tabs>
    </div>

    <el-dialog title="处理审核" :visible.sync="dialogFormVisible" center>
      <div class="merchant-enter-page__dialog-row">
        <span class="merchant-enter-page__dialog-label">入驻处理：</span>
        <el-radio-group v-model="status" @change="statusChange">
          <el-radio :label="1">同意入驻</el-radio>
          <el-radio :label="2">拒绝入驻</el-radio>
        </el-radio-group>
      </div>
      <div class="merchant-enter-page__dialog-row" v-if="status==2">
        <span class="merchant-enter-page__dialog-label merchant-enter-page__dialog-label--top">拒绝理由：</span>
        <el-input
          class="merchant-enter-page__dialog-textarea"
          type="textarea"
          :rows="4"
          v-model="refundReason"
          placeholder="请输入拒绝理由"
        ></el-input>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="disposeNoticeTo()">确 定</el-button>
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
        storeName: '',
        legalPhone: '',
        activeName: 'first',
        storeType: '',
        storeTypes: [{
            value: '',
            label: '全部'
          },
          {
            value: 1,
            label: '审核中'
          }, {
            value: 2,
            label: '通过'
          }, {
            value: 3,
            label: '拒绝'
          }
        ],
        status: 1,
        info: {
          stockDate: this.getNowTime(), //日期
        },
        id: '',
        createTimeStart: '',
        createTimeEnd: '',
        refundReason: '',
        auditTime: '',
        auditYears: '',
        isshow: true,
        tableDataLoading: true,
        dialogFormVisible: false,
        tableData: [],
		applyId:'',
      }
    },
    methods: {
      formatDate(row) {
        let date = new Date(row['create_time'] * 1000);
        let Y = date.getFullYear() + '-';
        let M = date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) + '-' : date.getMonth() + 1 + '-';
        let D = date.getDate() < 10 ? '0' + date.getDate() + ' ' : date.getDate() + ' ';
        let h = date.getHours() < 10 ? '0' + date.getHours() + ':' : date.getHours() + ':';
        let m = date.getMinutes() < 10 ? '0' + date.getMinutes() + ':' : date.getMinutes() + ':';
        let s = date.getSeconds() < 10 ? '0' + date.getSeconds() : date.getSeconds();
        return Y + M + D + h + m + s;
      },
      //处理默认选中当前日期
      getNowTime() {
        var now = new Date();
        var year = now.getFullYear(); //得到年份
        var month = now.getMonth(); //得到月份
        var date = now.getDate(); //得到日期
        month = month + 1;
        month = month.toString().padStart(2, "0");
        date = date.toString().padStart(2, "0");
        var defaultDate = `${year}-${month}-${date}`;
        return defaultDate;
        this.$set(this.info, "stockDate", defaultDate);
      },
      // 团长跳转详情页
      handleSizeChange(val) {
        this.size = val
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val
        this.dataSelect()
      },
      handleClick(tab, event) {
        if (tab._props.label == '入驻列表') {

          this.size = 10
          this.page = 1
          this.dataSelect()
        }
        // if (tab._props.label == '待处理') {
        // 	this.status = 1
        // 	this.size = 10
        // 	this.page = 1
        // 	this.dataSelect()
        // }
        // if (tab._props.label == '已通过') {
        // 	this.size = 10
        // 	this.page = 1
        // 	this.status = 2
        // 	this.dataSelect()
        // }
        // if (tab._props.label == '已拒绝') {
        // 	this.size = 10
        // 	this.page = 1
        // 	this.status = 3
        // 	this.dataSelect()
        // }
      },
      // select自动选择
      selectTrigger() {
        this.dataSelect()
      },
      // 查询
      select() {
		  this.page = 1
        this.dataSelect()
      },
      // 重置
      cleans() {
        this.storeName = ''
        this.legalPhone = ''
        this.storeType = ''
		this.page = 1
        this.dataSelect()
      },
      // 是否入驻
      statusChange(val) {
        if (val == 2) {
          this.isshow = true
		  this.refundReason = ''
        } else {
          this.isshow = false
		  this.refundReason = '同意'
        }
      },
      // // 处理跳转
      // dispose(row) {
      //   this.$router.push({
      //     path: '/merchDetails',
      //     query: {
      //       id: row.id
      //     }
      //   })
      // },
      //修改跳转
      couponUpdates(row) {
        this.$router.push({
          path: '/merchDetails',
          query: {
            id: row.id
          }
        })
      },
      // 获取数据列表
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('apply/selectApplyList'),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.page,
            'limit': this.size,
            'applyName': this.storeName,
            'applyPhone': this.legalPhone,
            'status': this.storeType,
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data
          this.tableData = returnData
        })
      },
	  // 处理弹框
	  dispose(row) {
		  this.applyId = row.applyId
	  	this.isshow = true
	  	this.refundReason = '同意'
	  	this.dialogFormVisible = true
	  },
	  disposeNoticeTo() {
	  	if (this.refundReason == '') {
	  		this.$notify({
	  			title: '提示',
	  			duration: 1800,
	  			message: '请输入拒绝理由',
	  			type: 'warning'
	  		});
	  		return
	  	}
	  	let id = this.$route.query.id
	  	this.$http({
	  		url: this.$http.adornUrl('apply/auditApply'),
	  		method: 'post',
	  		params: this.$http.adornParams({
	  			'ids': this.applyId,
	  			'status': this.status,
	  			'content': this.refundReason,
	  		})
	  	}).then(({
	  		data
	  	}) => {
	  		if (data.code == 0) {
	  			this.$message({
	  				message: '提交成功',
	  				type: 'success',
	  				duration: 1500,
	  			})
				this.dataSelect()
	  			this.dialogFormVisible = false
	  			this.status = 2
	  			this.refundReason = ''
	  			// this.$router.replace({
	  			// 	name: 'merchantEnter'
	  			// })
	  		}
	  	})
	  },
    },
    activated() {
      this.dataSelect()
    }
  }
</script>

<style scoped>
.merchant-enter-page {
  overflow-x: hidden;
}

.merchant-enter-page__title {
  margin: 8px 0 4px;
  font-size: 18px;
  font-weight: 600;
  color: var(--nf-text-primary, #1a2433);
  line-height: 1.4;
}

.merchant-enter-page__desc {
  margin: 0;
  font-size: 13px;
  color: var(--nf-text-sub, #909399);
  line-height: 1.5;
}

.merchant-enter-page__filter-header {
  margin-bottom: 12px;
  padding-bottom: 8px;
  font-size: 14px;
  font-weight: 500;
  color: var(--nf-text-primary, #1a2433);
  border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.merchant-enter-page__filter-body {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px 16px;
}

.merchant-enter-page__filter-item {
  display: inline-flex;
  align-items: center;
  gap: 8px;
}

.merchant-enter-page__filter-label {
  font-size: 13px;
  color: var(--nf-text-regular, #303133);
  white-space: nowrap;
}

.merchant-enter-page__filter-input {
  width: 200px;
}

.merchant-enter-page__filter-actions {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  margin-left: auto;
}

.merchant-enter-page__tabs >>> .el-tabs__header {
  margin-bottom: 0;
}

.merchant-enter-page__tabs >>> .el-tabs__nav-wrap::after {
  background-color: var(--nf-border, #e8eaed);
}

.merchant-enter-page__tabs >>> .el-tabs__item.is-active {
  color: var(--nf-brand, #ff3530);
}

.merchant-enter-page__tabs >>> .el-tabs__active-bar {
  background-color: var(--nf-brand, #ff3530);
}

.merchant-enter-page__table-card {
  margin-bottom: 0;
  margin-top: 0;
}

.merchant-enter-page__pagination {
  margin-top: 16px;
  padding-top: 12px;
  text-align: center;
  border-top: 1px solid var(--nf-border, #e8eaed);
}

.merchant-enter-page__dialog-row {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 10px;
}

.merchant-enter-page__dialog-label {
  flex-shrink: 0;
  width: 120px;
  text-align: right;
  font-size: 13px;
  color: var(--nf-text-regular, #303133);
  line-height: 32px;
}

.merchant-enter-page__dialog-label--top {
  align-self: flex-start;
  line-height: 32px;
}

.merchant-enter-page__dialog-textarea {
  flex: 1;
  max-width: 480px;
}

.merchant-enter-page >>> .el-table th {
  background: #f7f8fa !important;
  color: var(--nf-text-regular, #303133);
  font-weight: 500;
}

.merchant-enter-page >>> .el-table td,
.merchant-enter-page >>> .el-table th.is-leaf {
  border-bottom-color: var(--nf-border, #e8eaed);
}

.merchant-enter-page >>> .el-table::before {
  background-color: var(--nf-border, #e8eaed);
}

.merchant-enter-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
  background: #fafbfc;
}

.merchant-enter-page >>> .el-input__inner:focus,
.merchant-enter-page >>> .el-textarea__inner:focus {
  border-color: var(--nf-brand, #ff3530);
}

.merchant-enter-page >>> .el-button + .el-button {
  margin-left: 0;
  margin-top: 5px;
}

@media (max-width: 768px) {
  .merchant-enter-page__filter-body {
    flex-direction: column;
    align-items: stretch;
  }

  .merchant-enter-page__filter-item {
    width: 100%;
  }

  .merchant-enter-page__filter-input {
    flex: 1;
    width: auto;
    min-width: 0;
  }

  .merchant-enter-page__filter-actions {
    margin-left: 0;
    justify-content: flex-end;
  }
}
</style>
