<template>
	<div class="points-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">积分会员</span>
			<h1 class="points-page__title">积分明细</h1>
			<p class="points-page__desc">查看用户积分变动记录，支持按昵称、手机号及时间范围筛选查询</p>
		</div>

		<div class="nf-filter-card">
			<div class="points-page__filter-header">筛选条件</div>
			<div class="points-page__filter-body">
				<div class="points-page__filter-item">
					<span class="points-page__filter-label">用户昵称</span>
					<el-input
						class="points-page__filter-input"
						@keydown.enter.native="timeDate2"
						clearable
						placeholder="请输入用户昵称"
						v-model="userNameT"
					></el-input>
				</div>
				<div class="points-page__filter-item">
					<span class="points-page__filter-label">手机号</span>
					<el-input
						class="points-page__filter-input"
						@keydown.enter.native="timeDate2"
						clearable
						placeholder="请输入手机号"
						v-model="phoneT"
					></el-input>
				</div>
				<div class="points-page__filter-item">
					<span class="points-page__filter-label">开始时间</span>
					<el-date-picker
						class="points-page__filter-date"
						v-model="startTime"
						align="right"
						type="date"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
					></el-date-picker>
				</div>
				<div class="points-page__filter-item">
					<span class="points-page__filter-label">截止时间</span>
					<el-date-picker
						class="points-page__filter-date"
						v-model="endTime"
						align="right"
						type="date"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择截止时间"
					></el-date-picker>
				</div>
				<div class="points-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="timeDate2">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card points-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column prop="id" label="编号" width="80"></el-table-column>
				<el-table-column prop="userName" label="用户名" width="200">
					<template slot-scope="scope">
						<span class="points-page__link" @click="updates(scope.row)">{{ scope.row.userName }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号" width="160"></el-table-column>
				<el-table-column prop="content" label="内容"></el-table-column>
				<el-table-column prop="num" label="金额" width="100">
					<template slot-scope="scope">
						<span class="points-page__amount--minus" v-if="scope.row.type == 2">- {{ scope.row.num }}</span>
						<span class="points-page__amount--plus" v-if="scope.row.type == 1">+ {{ scope.row.num }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
			</el-table>
			<div class="points-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="limit"
					:current-page="page"
					layout="total,sizes, prev, pager, next,jumper"
					:total="tableData.total"
				></el-pagination>
			</div>
		</div>

		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="memberImg" :action="$http.adornUrl('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="memberImg" :src="memberImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input style="width:50%;" v-model="memberName" placeholder="请输入名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" placeholder="请输入排序"
					onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
  export default {
    data() {
      return {
        page: 1,
        limit: 10,
        tableDataLoading: true,
        dialogFormVisible: false,
        tableData: [],
        memberName: '',
        memberImg: '',
        memberId: '',
        sort: '',
        title: '添加',
        startTime: '',
        endTime: '',
        info: {
          stockDate: this.getNowTime(), //日期
        },
        info2: {
          stockDate2: this.getNowTime2(), //日期
        },
				phoneT:'',
				userNameT:'',
      }
    },
    methods: {
      //处理默认选中当前日期
      getNowTime() {
        var now = new Date()
        var year = now.getFullYear() //得到年份
        var month = now.getMonth() //得到月份
        var date = now.getDate() //得到日期
        month = month + 1
        month = month.toString().padStart(2, '0')
        date = date.toString().padStart(2, '0')
        var defaultDate = `${year}-${month}-${date}`
        return defaultDate
        this.$set(this.info, 'stockDate', defaultDate)
      },
      //处理默认选中当前日期
      getNowTime2() {
        var now = new Date()
        var year = now.getFullYear() //得到年份
        var month = now.getMonth() - now.getMonth() //得到月份
        var date = now.getDate() - now.getDate() + 1 //得到日期
        month = month + 1
        month = month.toString().padStart(2, '0')
        date = date.toString().padStart(2, '0')
        var defaultDate = `${year}-${month}-${date}`
        return defaultDate
        this.$set(this.info, 'stockDate', defaultDate)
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
      // 获取数据列表
      dataSelect() {

        this.tableDataLoading = true
        // if (this.endTime == '') {
        //   this.endTime = this.info.stockDate
        // }
        // if (this.startTime == '') {
        //   this.startTime = this.info2.stockDate2
        // }
        this.$http({
          url: this.$http.adornUrl('integral/selectIntegralDetailsList'),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.page,
            'limit': this.limit,
            'endTime': this.endTime,
            'startTime': this.startTime,
						'userName':this.userNameT,
						'phone':this.phoneT,
          })
        }).then(({
          data
        }) => {
          if (data && data.code === 0) {
            console.log('会员列表', data)
            this.tableDataLoading = false
            let returnData = data.data;
            this.tableData = returnData;
          }

        })
      },
      timeDate2() {
				this.page = 1
        this.dataSelect()
      },
			cleans(){
				this.phoneT = ''
				this.userNameT = ''
				this.page = 1
				this.startTime = ''
				this.endTime = ''
				this.dataSelect()
			},
      //上传成功
      handleAvatarSuccess(file) {
        this.memberImg = file.data
      },
      addNotice() {
        this.dialogFormVisible = true
      },
      handleCurrentChange(val) {
        this.page = val
        this.dataSelect()
      },
      handleSizeChange(val) {
        this.limit = val
        this.dataSelect()
      },
      // 添加banner图
      addNoticeTo() {
        if (this.memberImg == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请上传图片',
            type: 'warning'
          });
          return
        }
        if (this.memberName == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入名称',
            type: 'warning'
          });
          return
        }
        this.classify = 1
        if (this.title == '添加') {
          var url = 'member/insertMember'
        } else {
          var url = 'member/updateMember'
        }
        this.$http({
          url: this.$http.adornUrl(url),
          method: 'post',
          data: this.$http.adornData({
            'memberImg': this.memberImg,
            'memberId': this.memberId,
            'memberName': this.memberName,
            'sort': this.sort
          })
        }).then(({
          data
        }) => {
          this.dialogFormVisible = false
          this.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.memberImg = ''
              this.memberId = ''
              this.memberName = ''
              this.sort = ''
              this.title = '添加'
              this.dataSelect()
            }
          })
        })
      },
      // 修改
      amendBanner(index, rows, a) {
        if (a == 1) {
          this.pl = 1
        } else {
          this.pl = 0
        }
        this.dialogFormVisible = true
        this.id = rows.id
        this.memberImg = rows.memberImg
        this.memberId = rows.memberId
        this.sort = rows.sort
        this.memberName = rows.memberName
        this.title = '修改'
      },
      // 修改
      amendNoticeTo() {
        this.$http({
          url: this.$http.adornUrl(
            `?memberId=${this.memberId}&memberImg=${this.memberImg}&sort=${this.sort}&memberName=${this.memberName}`
          ),
          method: 'post',
          data: this.$http.adornData({})
        }).then(({
          data
        }) => {
          this.dialogFormVisible = false
          this.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.dataSelect()
            }
          })
        })
      },
      //删除一级
      deletes(row) {
        let delid = row.memberId
        this.$confirm(`确定删除此条信息?`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$http({
            url: this.$http.adornUrl(`member/deleteMemberById/?memberId=${delid}`),
            method: 'post',
            data: this.$http.adornData({})
          }).then(({
            data
          }) => {
            this.$message({
              message: '删除成功',
              type: 'success',
              duration: 1500,
              onClose: () => {
                this.dataSelect()
              }
            })
          })
        }).catch(() => {})
      },
    },
    mounted() {
      this.dataSelect()
    }
  }
</script>

<style scoped>
.points-page {
	overflow-x: hidden;
}

.points-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.points-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.points-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.points-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.points-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.points-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.points-page__filter-input {
	width: 200px;
}

.points-page__filter-date {
	width: 160px;
}

.points-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.points-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.points-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.points-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.points-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.points-page__amount--minus {
	color: var(--nf-brand, #ff3530);
}

.points-page__amount--plus {
	color: #006600;
}

.points-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.points-page >>> .el-table td,
.points-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.points-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.points-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.points-page >>> .el-input__inner:focus,
.points-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.points-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.points-page__filter-item {
		width: 100%;
	}

	.points-page__filter-input,
	.points-page__filter-date {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.points-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
