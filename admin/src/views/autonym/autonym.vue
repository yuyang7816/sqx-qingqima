<template>
	<div class="autonym-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">用户管理</span>
			<h1 class="autonym-page__title">实名认证</h1>
			<p class="autonym-page__desc">查看与管理用户实名认证申请，支持按状态、姓名筛选与审核操作</p>
		</div>

		<div class="nf-filter-card">
			<div class="autonym-page__filter-header">筛选条件</div>
			<div class="autonym-page__filter-body">
				<div class="autonym-page__filter-item">
					<span class="autonym-page__filter-label">状态</span>
					<el-select
						class="autonym-page__filter-select"
						v-model="statusT"
						placeholder="请选择状态"
						@change="select()"
					>
						<el-option
							v-for="item in statesnum"
							:key="item.value"
							:label="item.label"
							:value="item.value"
						></el-option>
					</el-select>
				</div>
				<div class="autonym-page__filter-item">
					<span class="autonym-page__filter-label">姓名</span>
					<el-input
						class="autonym-page__filter-input"
						@keydown.enter.native="select"
						placeholder="请输入姓名"
						v-model="userName"
						clearable
					></el-input>
				</div>
				<div class="autonym-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card autonym-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
				<el-table-column prop="id" label="编号" width="80" fixed="left"></el-table-column>
				<el-table-column prop="name" label="用户昵称">
					<template slot-scope="scope">
						<span
							v-if="scope.row.userEntity"
							class="autonym-page__link"
							@click="updates(scope.row)"
						>{{ scope.row.userEntity.userName ? scope.row.userEntity.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="name" label="姓名">
					<template slot-scope="scope">
						<span class="autonym-page__link" @click="updates(scope.row)">
							{{ scope.row.name ? scope.row.name : '未绑定' }}
						</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="电话">
					<template slot-scope="scope">
						<span v-if="scope.row.userEntity">{{ scope.row.userEntity.phone }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="idNumber" label="身份证号码" width="200"></el-table-column>
				<el-table-column prop="remek" label="审核内容" width="160"></el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
				<el-table-column fixed="right" prop="status" label="状态" width="160">
					<template slot-scope="scope">
						<span v-if="scope.row.status == 0">待审核</span>
						<span v-if="scope.row.status == 1">审核成功</span>
						<span v-if="scope.row.status == 2">已拒绝</span>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="160">
					<template slot-scope="scope">
						<el-button
							size="mini"
							type="primary"
							:disabled="scope.row.status !== 0 || !isAuth('autonym:shenhe')"
							@click="refuseClick(scope.row)"
							style="margin: 3px;"
						>拒绝</el-button>
						<el-button
							size="mini"
							type="primary"
							:disabled="scope.row.status !== 0 || !isAuth('autonym:shenhe')"
							@click="passClicks(scope.row)"
							style="margin: 3px;"
						>通过</el-button>
						<el-button
							size="mini"
							type="warning"
							:disabled="!isAuth('autonym:update')"
							@click="updateClicks(scope.row)"
							style="margin: 3px;"
						>修改</el-button>
						<el-button
							size="mini"
							type="danger"
							:disabled="!isAuth('autonym:delete')"
							@click="deleteClicks(scope.row)"
							style="margin: 3px;"
						>删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="autonym-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[5, 10, 20, 30, 50, 100]"
					:page-size="limit"
					:current-page="page"
					layout="total,sizes, prev, pager, next,jumper"
					:total="tableData.totalCount"
				></el-pagination>
			</div>
		</div>

		<!-- 任务拒绝弹框 -->
		<el-dialog title="审核拒绝" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">拒绝理由：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入拒绝理由"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="修改认证信息" :visible.sync="dialogFormVisibleR" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">姓名：</span>
				<el-input style="width:50%;" v-model="name" type="text" placeholder="请输入姓名"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">身份证号：</span>
				<el-input style="width:50%;" v-model="idNumber" type="text" placeholder="请输入身份证号"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleR = false">取 消</el-button>
				<el-button type="primary" @click="refusetoUp()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				content: '',
				status: '',
				statusT:'',
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待审核'
					}, {
						value: 1,
						label: '审核成功'
					}, {
						value: 2,
						label: '拒绝'
					}
				],
				userName: '',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				checkBoxData: [], //多选框选择的值
				// 修改信息
				birth:'',
				classifyIds:'',
				phone: '',
				name: '',
				sex:'',
				idNumber: '',
				front: '',
				back: '',
				avatar:'',
				details:'',
				userId: '',
				dialogFormVisibleR: false,
				userIds:'',
				percentage1: 0,
				percentage2:0,
				skillImg:[],
				lifePhoto:[],
				info: {
					stockDate: this.getNowTime(), //日期
				},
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
			// 多选
			changeFun(val) {
				this.checkBoxData = val;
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
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			//任务通过
			passClick(id) {
				this.status = 1
				this.content = '同意'
				var ids = id ? [id] : this.checkBoxData.map(item => {
					return item.id
				})
				this.$http({
					url: this.$http.adornUrl(
						`student/auditStudentAuthentication/${ids}/${this.status}/${this.content}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					}
				})
			},
			//单条任务通过
			passClicks(row) {
				this.status = 1
				this.content = '同意'
				this.$http({
					url: this.$http.adornUrl(`userCertification/auditorUserCertification`),
					method: 'post',
					params: this.$http.adornParams({
						'status': this.status,
						'userId': row.userId,
						'remek':''
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					}

				})
			},
			//任务拒绝
			refuseClick(rows) {
				this.status = 2
				this.helpTakeId = rows.userId
				this.content = ''
				this.dialogFormVisible = true
			},
			refuseto() {
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入拒绝理由',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl(`userCertification/auditorUserCertification`),
					method: 'post',
					params: this.$http.adornParams({
						'status': this.status,
						'userId': this.helpTakeId,
						'remek':this.content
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
							this.content = ''
							this.status = ''
							this.dataSelect()
						}
					})
				})
			},
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.statusT = ''
				this.userName = ''
				this.dataSelect()
			},
			// 获取派单数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('userCertification/queryCertification'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'status': this.statusT,
						'name': this.userName
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 删除认证
			deleteClicks(row){
				this.$confirm(`确定要删除此条信息?删除后无法恢复！`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('userCertification/deleteCertification'),
						method: 'post',
						params: this.$http.adornParams({
							'id':row.id
						})
					}).then(({
						data
					}) => {
						if(data.code==0){
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {
								}
							})
						}
						
					})
				}).catch(() => {})
			},
			// 修改弹框
			updateClicks(row){
				this.birth = row.birth
				this.ids = row.id
				this.classifyIds = row.classifyId
				this.name = row.name
				this.sex = row.sex
				this.details = row.details
				this.percentage1 = 0
				this.percentage2 = 0
				// this.skillImg = row.skillImg
				// this.lifePhoto = row.lifePhoto
				this.phone = row.userEntity.phone
				this.idNumber = row.idNumber
				this.front = row.front
				this.avatar = row.avatar
				this.back = row.back
				this.userId = row.userId
				this.dialogFormVisibleR = true
			},
			// 确认修改
			refusetoUp() {
				
				this.$http({
					url: this.$http.adornUrl('userCertification/updateCertification'),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.userId,
						// 'classifyId': this.classifyIds,
						'name': this.name,
						// 'sex':this.sex,
						// 'address':this.address,
						// 'lifePhoto':this.lifePhoto.toString(),
						// 'skillImg':this.skillImg.toString(),
						// 'phone':this.phone,
						'details':this.details,
						'idNumber': this.idNumber,
						'front': this.front,
						// 'avatar':this.avatar,
						'back': this.back,
						'birth': this.birth,
						'id':this.ids
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisibleR = false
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
			// 上传
			handleAvatarSuccess1(file, fileList) {
				this.front = file.data
			},
			handleAvatarSuccess2(file, fileList) {
				this.back = file.data
			},
			handleAvatarSuccess5(file, fileList) {
				this.avatar = file.data
			},
			handleUploadSuccess3(file, fileList) {
				this.skillImg.push(file.data)
				console.log('this.contentImg', this.skillImg)
			},
			onprogress1(event, file, fileList) {
				console.log('详情图上传进度', parseInt(event.percent))
				this.percentage1 = parseInt(event.percent)
			},
			handleUploadSuccess4(file, fileList) {
				this.lifePhoto.push(file.data)
				console.log('this.contentImg', this.lifePhoto)
			},
			onprogress2(event, file, fileList) {
				console.log('event, file, fileList', parseInt(event.percent))
				this.percentage2 = parseInt(event.percent)
			},
			// 删除
			clear1(index) {
				this.skillImg.splice(index, 1);
			},
			clear2(index) {
				this.lifePhoto.splice(index, 1);
			},
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.autonym-page {
	overflow-x: hidden;
}

.autonym-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.autonym-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.autonym-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.autonym-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.autonym-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.autonym-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.autonym-page__filter-input {
	width: 200px;
}

.autonym-page__filter-select {
	width: 150px;
}

.autonym-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.autonym-page__table-card {
	margin-bottom: 0;
}

.autonym-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.autonym-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.autonym-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.autonym-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.autonym-page >>> .el-table td,
.autonym-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.autonym-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.autonym-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.autonym-page >>> .el-input__inner:focus,
.autonym-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.autonym-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.autonym-page__filter-item {
		width: 100%;
	}

	.autonym-page__filter-input,
	.autonym-page__filter-select {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.autonym-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>

<style>
.imgs {
	position: relative;
	border-radius: 6px;
	width: 148px;
	height: 148px;
	margin-right: 10px;
	display: inline-block;
}

.dels {
	position: absolute;
	top: 0;
	left: 0;
	display: none;
}

.dels .el-icon-delete {
	line-height: 148px;
	padding-left: 58px;
	font-size: 25px;
	color: #fff;
}

.imgs:hover .dels {
	width: 100%;
	height: 100%;
	background: #000;
	display: block;
	opacity: 0.5;
}
</style>
