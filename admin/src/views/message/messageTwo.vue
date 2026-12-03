<template>
	<div class="message-two-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">资讯管理</span>
			<h1 class="message-two-page__title">资讯列表</h1>
			<p class="message-two-page__desc">管理资讯内容，支持按分类、标题筛选与增删改</p>
		</div>

		<div class="nf-filter-card">
			<div class="message-two-page__filter-header">筛选条件</div>
			<div class="message-two-page__filter-body">
				<div class="message-two-page__filter-item">
					<span class="message-two-page__filter-label">分类</span>
					<el-select
						class="message-two-page__filter-select"
						v-model="platform1"
						placeholder="请选择分类"
						@change="animeDat4()"
					>
						<el-option v-for="item in platformData" :key="item.id" :label="item.title" :value="item.id">
						</el-option>
					</el-select>
				</div>
				<div class="message-two-page__filter-item">
					<span class="message-two-page__filter-label">标题</span>
					<el-input
						class="message-two-page__filter-input"
						@keydown.enter.native="animeDat4"
						clearable
						placeholder="请输入标题"
						v-model="titleT"
					></el-input>
				</div>
				<div class="message-two-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="animeDat4()">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="animeDat()">重置</el-button>
				</div>
			</div>
		</div>

		<div class="message-two-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="资讯列表" name="first">
					<div class="nf-table-card message-two-page__table-card">
						<div class="message-two-page__toolbar">
							<el-button
								size="small"
								type="primary"
								icon="document"
								:disabled="!isAuth('message:add')"
								@click="addNotice"
							>添加</el-button>
						</div>
						<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
							<el-table-column prop="id" label="编号" width="80">
							</el-table-column>
							<el-table-column prop="messageInfo.title" label="分类">
							</el-table-column>
							<el-table-column prop="title" label="标题">
							</el-table-column>
							<el-table-column prop="image" label="图片" width="100">
								<template slot-scope="scope">
									<div v-if="scope.row.image">
										<el-popover placement="top-start" title="" trigger="hover">
											<img style="width: 50px; height: 50px" :src="scope.row.image" alt="" slot="reference">
											<img style="width: 300px; height: auto" :src="scope.row.image" alt="">
										</el-popover>
									</div>
								</template>
							</el-table-column>
							<el-table-column prop="content" label="内容">
								<template slot-scope="scope">
									<el-popover placement="top-start" title="" trigger="hover">
										<div
											class="message-two-page__content-preview"
											slot="reference"
										>{{scope.row.content}}</div>
										<div style="width: 500px;" class="_divs" v-html="scope.row.content"></div>
									</el-popover>
								</template>
							</el-table-column>
							<el-table-column prop="createAt" label="创建时间" width="160">
							</el-table-column>
							<el-table-column label="操作" width="150">
								<template slot-scope="scope">
									<el-button size="mini" type="primary" :disabled="!isAuth('message:update')"
										@click="updates(scope.row)">修改
									</el-button>
									<el-button size="mini" type="danger" :disabled="!isAuth('message:delete')"
										@click="deletes(scope.row)">删除
									</el-button>
								</template>
							</el-table-column>
						</el-table>
						<div class="message-two-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[5, 10, 15, 20]" :page-size="limit" :current-page="page"
								layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>
			</el-tabs>
		</div>

		<el-dialog title="添加" :visible.sync="dialogFormVisible" center width="80%">
			<div style="margin-bottom: 10px;" v-if="state==3">
				<span style="width: 200px;display: inline-block;text-align: right;">分类名称：</span>
				<el-input style="width:50%;" v-model="title" placeholder="请输入分类名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;" v-if="state==4">
				<span  style="width: 200px;display: inline-block;text-align: right;">分类：</span>
				<el-select v-model="platform" placeholder="请选择分类" style="width:50%">
					<el-option v-for="item in platformData" :key="item.id" :label="item.title" :value="item.id">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin-bottom: 10px;" v-if="state==4">
				<span style="width: 200px;display: inline-block;text-align: right;">标题：</span>
				<el-input style="width:50%;" v-model="title" placeholder="请输入标题"></el-input>
			</div>
			<div style="margin-bottom: 10px;" v-if="state==4">
				<div style="display: flex;align-items: center;margin: 2% 0;">
					<span style="display: inline-block;text-align: right;width: 200px;">图片：</span>
					<div
						style="width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
						<el-upload class="avatar-uploader" v-model="image" :action="$http.adornUrlUp('alioss/upload')"
							:show-file-list="false" :on-success="handleAvatarSuccess3">
							<img v-if="image" :src="image" class="avatar"
								style="width: 148px;height: 148px;border-radius:6px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon"
								style="font-size: 28px;color: #8c939d"></i>
						</el-upload>
					</div>
				</div>
			</div>
			<div style="margin-bottom: 10px;" v-if="state==4">
				<span style="width: 200px;display: inline-block;text-align: right;">内容：</span>
				<quill-editor ref="myTextEditor" v-model="content" :options="quillOption"
					style="padding-bottom: 50px;height: 500px;width: 50%;display: inline-table;margin-bottom: 60px;">
				</quill-editor>
			</div>

			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="修改" :visible.sync="dialogFormVisible1" center width="80%">
			<el-form :model="form">
				<el-form-item label="分类名称：" :label-width="formLabelWidth" v-if="state==3">
					<el-input v-model="title" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="分类：" :label-width="formLabelWidth" v-if="state==4">
					<el-select v-model="platform" placeholder="请选择分类" style="width:50%">
						<el-option v-for="item in platformData" :key="item.id" :label="item.title" :value="item.id">
						</el-option>
					</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
				</el-form-item>
				<el-form-item label="标题：" :label-width="formLabelWidth" v-if="state==4">
					<el-input v-model="title" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="图片：" :label-width="formLabelWidth" v-if="state==4">
					<div
						style="width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
						<el-upload class="avatar-uploader" v-model="image" :action="$http.adornUrlUp('alioss/upload')"
							:show-file-list="false" :on-success="handleAvatarSuccess3">
							<img v-if="image" :src="image" class="avatar"
								style="width: 148px;height: 148px;border-radius:6px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon"
								style="font-size: 28px;color: #8c939d"></i>
						</el-upload>
					</div>
				</el-form-item>
				<el-form-item label="内容：" :label-width="formLabelWidth" v-if="state==4">
					<quill-editor ref="myTextEditor" v-model="content" :options="quillOption"
						style="padding-bottom: 50px;height: 500px;width: 80%;display: inline-table;margin-bottom: 60px;">
					</quill-editor>
				</el-form-item>

			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="amendNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	import {
		quillEditor
	} from 'vue-quill-editor'
	import 'quill/dist/quill.core.css'
	import 'quill/dist/quill.snow.css'
	import 'quill/dist/quill.bubble.css'
	import quillConfig from '../selfShop/quill-config.js'
	import axios from 'axios';
	export default {
		components: {
			quillEditor
		},
		data() {
			return {
				limit: 10,
				page: 1,
				state: 4,
				url: '',
				title: '',
				image: '',
				content: '',

				id: '',
				titleT:'',
				form: {
					id: '',
					title: '',
					url: '',
					type: '',
					state: '',
					types: [{
							value: 'word',
							label: '文字'
						},
						{
							value: 'url',
							label: '链接'
						}
					],
				},
				phone: '',
				content: '',
				flag: 1,
				flags: [{
						value: 1,
						label: '单个用户'
					},
					{
						value: 2,
						label: '全部用户'
					}
				],
				formLabelWidth: '200px',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible: false,
				tableData: [],
				radio: '',
				clStatus: '',
				messageId: '',
				platform: '',
				platform1: '',
				platformData:[],

				dialogFormVisibleDx: false,
				quillOption: quillConfig,

			}
		},
		methods: {
			//上传成功
			handleAvatarSuccess3(file, fileList) {
				console.log(file)
				this.image = file.data
			},
			// 详情跳转
			updataDetails(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				});
			},
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleClick(tab, event) {
				this.titleT = ''
				this.platform1 = ''
				if (tab._props.label == '资讯分类') {
					this.page = 1
					this.limit = 10
					this.state = 3
					
					this.dataSelect()
				}
				if (tab._props.label == '资讯列表') {
					this.page = 1
					this.limit = 5
					this.state = 4
					this.dataSelect()
				}


			},

			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl(`message/selectMessageByType`),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': this.state,
						'platform': this.platform1,
						'title':this.titleT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (this.state == 2) {
						for (var i in data.data.list) {
							var a = data.data.list[i].content.toString()
							console.log('aaaaa', a)
							if (a == '我要注销账号！') {
								data.data.list[i].content = a
							} else {
								var b = JSON.parse(a)
								if (data.data.list[i].content) {
									data.data.list[i].content = b.content
								}
							}

						}
					}
					
					let returnData = data.data;
					this.tableData = returnData
					if(this.state == 3){
						this.platformData = returnData.list
					}
				})
			},
			//审核弹框
			refuseClick(rows) {
				this.radio = ''
				this.clStatus = ''
				this.content = ''
				this.messageId = rows.id
				this.platform = rows.platform
				this.dialogFormVisible = true
			},
			//提交审核
			refuseto() {
				if (this.radio === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择审核结果',
						type: 'warning'
					});
					return
				}
				if (this.radio === 1) {
					if (this.content == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入拒绝理由',
							type: 'warning'
						});
						return
					}
				}
				if (this.radio === 0) {
					if (this.clStatus === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请选择处理结果',
							type: 'warning'
						});
						return
					}
				}
				if (this.radio === 0) {
					if (this.clStatus === 2) {
						if (this.content == '') {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '请输入处理原因',
								type: 'warning'
							});
							return
						}
					}
				}

				var status = ''
				if (this.radio === 1) {
					status = 1
				} else {
					if (this.clStatus === 0) {
						status = 2
					}
					if (this.clStatus === 1) {
						status = 3
					}
					if (this.clStatus === 2) {
						status = 4
					}
				}

				this.$http({
					url: this.$http.adornUrl('message/auditMessage'),
					method: 'post',
					params: this.$http.adornParams({
						'messageId': this.messageId,
						'status': status,
						'auditContent': this.content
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
								this.content = ''
								this.status = -1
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
			animeDat4() {
				this.page = 1
				this.dataSelect()
			},
			animeDat() {
				this.titleT = ''
				this.platform1 = ''
				this.page = 1
				this.dataSelect()
				this.dataSelectFl()
			},
			// 添加公告弹框
			addNotice() {
				this.url = ''
				this.title = ''
				this.type = ''
				this.platform = ''
				this.dialogFormVisible = true
			},
			// 添加公告
			releasNoticeTo() {
				if(this.state==3){
					if (this.title == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入分类名称',
							type: 'warning'
						})
						return
					}
				}else{
					if (this.title == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入标题',
							type: 'warning'
						})
						return
					}
				}


				this.$http({
					url: this.$http.adornUrl('message/add'),
					method: 'post',
					data: this.$http.adornData({
						'state': this.state,
						'image': this.image,
						'title': this.title,
						'content': this.content,
						'platform':this.platform,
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
			// 修改弹框
			updates(rows) {

				this.id = rows.id
				this.title = rows.title
				this.content = rows.content
				this.image = rows.image
				this.platform = rows.platform
				this.dialogFormVisible1 = true
			},
			// 修改商品类别
			amendNoticeTo() {
				if(this.state==3){
					if (this.title == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入分类名称',
							type: 'warning'
						})
						return
					}
				}else{
					if (this.title == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入标题',
							type: 'warning'
						})
						return
					}
				}
				
				this.$http({
					url: this.$http.adornUrl('message/update'),
					method: 'post',
					data: this.$http.adornData({
						'id': this.id,
						'state': this.state,
						'image': this.image,
						'title': this.title,
						'content': this.content,
						'platform':this.platform,
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.dialogFormVisible1 = false
						this.$message({
							message: '操作成功',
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
			},
			// 删除公告
			deletes(row) {
				let delid = row.id
				this.id = delid
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`/message/delete/${this.id}`),
						method: 'get',
						params: this.$http.adornParams({})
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
			// 获取分类数据列表
			dataSelectFl() {
				this.$http({
					url: this.$http.adornUrl(`message/selectMessageByType`),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': 3,
						'platform': this.platform1,
						'title':this.titleT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.platformData = returnData.list
				})
			},
		},
		mounted() {
			this.dataSelectFl()
			this.dataSelect()
		}
	};
</script>

<style scoped>
.message-two-page {
	overflow-x: hidden;
}

.message-two-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.message-two-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.message-two-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.message-two-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.message-two-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.message-two-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.message-two-page__filter-input {
	width: 200px;
}

.message-two-page__filter-select {
	width: 200px;
}

.message-two-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.message-two-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.message-two-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.message-two-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.message-two-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.message-two-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.message-two-page__toolbar {
	display: flex;
	justify-content: flex-end;
	margin-bottom: 12px;
}

.message-two-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.message-two-page__content-preview {
	display: -webkit-box;
	-webkit-box-orient: vertical;
	-webkit-line-clamp: 3;
	overflow: hidden;
	max-height: 80px;
}

.message-two-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.message-two-page >>> .el-table td,
.message-two-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.message-two-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.message-two-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.message-two-page >>> .el-input__inner:focus,
.message-two-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.message-two-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.message-two-page__filter-item {
		width: 100%;
	}

	.message-two-page__filter-input,
	.message-two-page__filter-select {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.message-two-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>

<style>
._divs {
	>p {
		width: 100%;

		>img {
			width: 100% !important;
		}
	}
}
</style>
