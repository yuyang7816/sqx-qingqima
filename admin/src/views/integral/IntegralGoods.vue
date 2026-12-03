<template>
	<div class="about-ball-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">活动管理</span>
			<h1 class="about-ball-page__title">报名列表</h1>
			<p class="about-ball-page__desc">查看与管理活动报名记录，支持按状态、活动名称、用户等筛选与导出</p>
		</div>

		<div class="nf-filter-card">
			<div class="about-ball-page__filter-header">筛选条件</div>
			<div class="about-ball-page__filter-body">
				<div class="about-ball-page__filter-item">
					<span class="about-ball-page__filter-label">状态</span>
					<el-select
						class="about-ball-page__filter-select"
						v-model="statusT"
						@change="Notice()"
						clearable
						placeholder="全部"
					>
						<el-option v-for="item in statuss" :key="item.value" :label="item.title" :value="item.id"></el-option>
					</el-select>
				</div>
				<div class="about-ball-page__filter-item">
					<span class="about-ball-page__filter-label">活动名称</span>
					<el-input
						class="about-ball-page__filter-input"
						@keydown.enter.native="Notice"
						placeholder="请输入活动名称"
						v-model="nameT"
						clearable
					></el-input>
				</div>
				<div class="about-ball-page__filter-item">
					<span class="about-ball-page__filter-label">报名用户</span>
					<el-input
						class="about-ball-page__filter-input"
						@keydown.enter.native="Notice"
						placeholder="请输入报名用户"
						v-model="userNameT"
						clearable
					></el-input>
				</div>
				<div class="about-ball-page__filter-item">
					<span class="about-ball-page__filter-label">用户手机号</span>
					<el-input
						class="about-ball-page__filter-input"
						@keydown.enter.native="Notice"
						placeholder="请输入用户手机号"
						v-model="phoneT"
						clearable
					></el-input>
				</div>
				<div class="about-ball-page__filter-item">
					<span class="about-ball-page__filter-label">开始时间</span>
					<el-date-picker
						class="about-ball-page__filter-date"
						v-model="startTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
					></el-date-picker>
				</div>
				<div class="about-ball-page__filter-item">
					<span class="about-ball-page__filter-label">截止时间</span>
					<el-date-picker
						class="about-ball-page__filter-date"
						v-model="endTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择截止时间"
					></el-date-picker>
				</div>
				<div class="about-ball-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="Notice">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="clear">重置</el-button>
					<el-button size="small" type="warning" icon="el-icon-download" @click="exportBtn">导出Excel</el-button>
				</div>
			</div>
			<p class="about-ball-page__export-tip">* 导出数据提示：导出数据前请进行时间或者状态等筛选，否则导出数据量过多易出现卡顿或系统崩溃</p>
		</div>

		<div class="nf-table-card about-ball-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
				<el-table-column fixed prop="id" label="编号" width="50"></el-table-column>
				<el-table-column prop="userName" label="报名用户" width="120" fixed="left">
					<template slot-scope="scope">
						<span
							class="about-ball-page__link"
							@click="updatesvideo(scope.row.userId)"
						>{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像">
					<template slot-scope="scope">
						<img :src="scope.row.avatar" width="60" height="60" />
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="用户手机号"></el-table-column>
				<el-table-column prop="name" label="活动名称"></el-table-column>
				<el-table-column prop="titleImg" label="封面图" width="100">
					<template slot-scope="scope">
						<div v-if="scope.row.titleImg">
							<div
								v-for="(item, index) in scope.row.titleImg.split(',')"
								:key="index"
								class="about-ball-page__cover-thumb"
							>
								<el-popover placement="top-start" title="" trigger="hover">
									<img class="about-ball-page__cover-preview" :src="item" alt="" slot="reference" />
									<img class="about-ball-page__cover-large" :src="item" alt="" />
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="startTime" label="活动开始时间" width="160"></el-table-column>
				<el-table-column prop="endTime" label="活动结束时间" width="160"></el-table-column>
				<el-table-column prop="createTime" label="创建时间"></el-table-column>
				<el-table-column prop="status" label="报名状态" fixed="right">
					<template slot-scope="scope">
						<span v-if="scope.row.status == 1" class="about-ball-page__status about-ball-page__status--active">报名中</span>
						<span v-if="scope.row.status == 2" class="about-ball-page__status about-ball-page__status--cancel">取消报名</span>
						<span v-if="scope.row.status == 3" class="about-ball-page__status about-ball-page__status--end">活动结束</span>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="180" fixed="right">
					<template slot-scope="scope">
						<el-button size="mini" type="warning" @click="quxiao(scope.row)" v-if="scope.row.status == 1">取消</el-button>
						<el-button size="mini" type="danger" @click="deletes(scope.row)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="about-ball-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="limit"
					:current-page="page"
					layout="total,sizes, prev, pager, next,jumper"
					:total="tableData.totalCount"
				></el-pagination>
			</div>
		</div>

		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">售价：</span>
				<el-input style="width:50%;" v-model="price" placeholder="请输入售价"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">到账金额：</span>
				<el-input style="width:50%;" v-model="money" placeholder="请输入到账金额"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">赠送金额：</span>
				<el-input style="width:50%;" v-model="giveMoney" placeholder="请输入金额数量"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">充值描述：</span>
				<el-input style="width:50%;" v-model="payContent" placeholder="请输入充值描述"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input
					style="width:50%;"
					v-model="sort"
					placeholder="请输入排序"
					onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"
				></el-input>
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
				price: '',
				memberImg: '',
				memberId: '',
				money: '',
				wxGoodsId: '',
				productId: '',
				giveMoney: '',
				sort: '',
				payContent: '',
				payClassifyId: '',
				title: '添加',
				userNameT: '',
				nameT: '',
				phoneT: '',
				statusT: '',
				statuss: [{
						id: '',
						title: '全部'
					},
					{
						id: 1,
						title: '报名中'
					},
					{
						id: 2,
						title: '取消报名'
					},
					{
						id: 3,
						title: '活动结束'
					}
				],
				startTime: '',
				endTime: ''
			}
		},
		methods: {
			updatesvideo(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}
			},
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('sign/selectSignList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'nickName': this.userNameT,
						'phone': this.phoneT,
						'status': this.statusT,
						'name': this.nameT,
						'informationId': '',
						'integralStatus': '',
						'startTime': this.startTime,
						'endTime': this.endTime
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						let returnData = data.data
						this.tableData = returnData
					}
				})
			},
			handleAvatarSuccess(file) {
				this.memberImg = file.data
			},
			clear() {
				this.page = 1
				this.nameT = ''
				this.userNameT = ''
				this.phoneT = ''
				this.statusT = ''
				this.startTime = ''
				this.endTime = ''
				this.dataSelect()
			},
			Notice() {
				this.page = 1
				this.dataSelect()
			},
			addNotice() {
				this.money = ''
				this.memberId = ''
				this.price = ''
				this.giveMoney = ''
				this.sort = ''
				this.payContent = ''
				this.title = '添加'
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
			addNoticeTo() {
				if (this.price === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入售价',
						type: 'warning'
					})
					return
				}
				if (this.money === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入到账金额',
						type: 'warning'
					})
					return
				}
				if (this.payContent == '' && this.giveMoney === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '赠送金额 和 充值描述 不能同时为空',
						type: 'warning'
					})
					return
				}

				this.classify = 1
				if (this.title == '添加') {
					var url = 'payClassify/insertPayClassify'
				} else {
					var url = 'payClassify/updatePayClassify'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'money': this.money,
						'memberId': this.memberId,
						'price': this.price,
						'sort': this.sort,
						'giveMoney': this.giveMoney,
						'payClassifyId': this.payClassifyId,
						'payContent': this.payContent
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
				})
			},
			amendBanner(index, rows, a) {
				this.dialogFormVisible = true
				this.payClassifyId = rows.payClassifyId
				this.money = rows.money
				this.sort = rows.sort
				this.giveMoney = rows.giveMoney
				this.price = rows.price
				this.payContent = rows.payContent
				this.title = '修改'
			},
			quxiao(row) {
				let delid = row.id
				this.$confirm(`确定取消报名?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`sign/updateSignStatus?id=${delid}`),
						method: 'post',
						params: this.$http.adornParams({})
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
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			deletes(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`sign/deleteSignById?ids=${delid}`),
						method: 'post',
						params: this.$http.adornParams({})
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
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			exportBtn() {
				this.$http({
					url: this.$http.adornUrl('sign/excelSignList'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						'nickName': this.userNameT,
						'phone': this.phoneT,
						'status': this.statusT,
						'name': this.nameT,
						'informationId': '',
						'integralStatus': '',
						'startTime': this.startTime,
						'endTime': this.endTime
					})
				}).then(({
					data
				}) => {
					let blob = new Blob([data], {
						type: 'application/vnd.ms-excel,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
					})
					if (window.navigator.msSaveOrOpenBlob) {
						navigator.msSaveBlob(blob)
					} else {
						let url = window.URL.createObjectURL(blob)
						let elink = document.createElement('a')
						elink.download = '报名列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.about-ball-page {
	overflow-x: hidden;
}

.about-ball-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.about-ball-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.about-ball-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.about-ball-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.about-ball-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.about-ball-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.about-ball-page__filter-input {
	width: 200px;
}

.about-ball-page__filter-select {
	width: 150px;
}

.about-ball-page__filter-date {
	width: 160px;
}

.about-ball-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.about-ball-page__export-tip {
	margin: 12px 0 0;
	padding-top: 12px;
	font-size: 12px;
	color: #e6a23c;
	line-height: 1.5;
	border-top: 1px dashed var(--nf-border, #e8eaed);
}

.about-ball-page__table-card {
	margin-bottom: 0;
}

.about-ball-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.about-ball-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.about-ball-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.about-ball-page__cover-thumb {
	display: inline-block;
	margin: 3px;
}

.about-ball-page__cover-preview {
	width: 50px;
	height: 50px;
	object-fit: cover;
	border-radius: 4px;
}

.about-ball-page__cover-large {
	width: 300px;
	height: auto;
}

.about-ball-page__status {
	font-size: 13px;
}

.about-ball-page__status--active {
	color: var(--nf-brand, #ff3530);
}

.about-ball-page__status--cancel {
	color: #909399;
}

.about-ball-page__status--end {
	color: #606266;
}

.about-ball-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.about-ball-page >>> .el-table td,
.about-ball-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.about-ball-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.about-ball-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.about-ball-page >>> .el-input__inner:focus,
.about-ball-page >>> .el-select .el-input.is-focus .el-input__inner {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.about-ball-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.about-ball-page__filter-item {
		width: 100%;
	}

	.about-ball-page__filter-input,
	.about-ball-page__filter-select,
	.about-ball-page__filter-date {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.about-ball-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
		flex-wrap: wrap;
	}
}
</style>
