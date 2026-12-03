<template>
	<div class="home-channel-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">轮播配置</span>
			<h1 class="home-channel-page__title">首页渠道配置</h1>
			<p class="home-channel-page__desc">管理首页渠道入口，支持 PC/移动端图片、链接与启用状态配置</p>
		</div>

		<div class="home-channel-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="首页渠道配置" name="first">
					<div class="nf-table-card home-channel-page__table-card">
						<div class="home-channel-page__toolbar">
							<el-button
								size="small"
								type="primary"
								icon="document"
								:disabled="!isAuth('bannerList:add')"
								@click="addNotice"
							>添加</el-button>
						</div>
						<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
							<el-table-column fixed prop="id" label="编号" width="50"></el-table-column>
							<el-table-column prop="imageUrl" label="PC端图片">
								<template slot-scope="scope">
									<img
										class="home-channel-page__thumb"
										:src="scope.row.imageUrl"
										width="60"
										height="60"
									/>
								</template>
							</el-table-column>
							<el-table-column prop="phoneImageUrl" label="移动端图片">
								<template slot-scope="scope">
									<img
										class="home-channel-page__thumb"
										:src="scope.row.phoneImageUrl"
										width="60"
										height="60"
									/>
								</template>
							</el-table-column>
							<el-table-column prop="name" label="名称"></el-table-column>
							<el-table-column prop="url" label="PC链接"></el-table-column>
							<el-table-column prop="phoneUrl" label="移动链接"></el-table-column>
							<el-table-column prop="state" label="状态" width="100">
								<template slot-scope="scope">
									<span v-if="scope.row.state == 1">显示</span>
									<span v-if="scope.row.state == 2" class="home-channel-page__status-hidden">隐藏</span>
								</template>
							</el-table-column>
							<el-table-column prop="state" label="是否启用" width="100">
								<template slot-scope="scope">
									<el-switch
										v-model="scope.row.state"
										@change="change(scope.row.state, scope.row)"
										:disabled="!isAuth('bannerList:update')"
										:active-value="openValue"
										:inactive-value="closeValue"
										active-color="#13ce66"
										inactive-color="#ff4949"
									></el-switch>
								</template>
							</el-table-column>
							<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
							<el-table-column label="操作" width="180">
								<template slot-scope="scope">
									<el-button
										size="mini"
										type="primary"
										:disabled="!isAuth('bannerList:update')"
										@click="amendBanner(scope.$index, scope.row)"
									>修改</el-button>
									<el-button
										size="mini"
										type="danger"
										:disabled="!isAuth('bannerList:delete')"
										@click="deletes(scope.row)"
									>删除</el-button>
								</template>
							</el-table-column>
						</el-table>
						<div class="home-channel-page__pagination">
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
				</el-tab-pane>
			</el-tabs>
		</div>

		<!-- 动态轮播图、首页、我的页面、约玩页面等配置 添加弹框 -->
		<el-dialog title="添加" :visible.sync="dialogFormVisible5" center>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">PC端图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="imageUrl" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="imageUrl" :src="imageUrl" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">移动端图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="phoneImageUrl" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess3">
						<img v-if="phoneImageUrl" :src="phoneImageUrl" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input style="width:50%;" v-model="name" placeholder="请输入名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">PC链接：</span>
				<el-input style="width:50%;" v-model="url" placeholder="请输入PC链接"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">移动链接：</span>
				<el-input style="width:50%;" v-model="phoneUrl" placeholder="请输入移动链接"></el-input>
			</div>
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">备注：</span>
				<el-input style="width:50%;" v-model="describes" placeholder="请输入描述"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible5 = false">取 消</el-button>
				<el-button type="primary" v-if="!tableDataLoadingT" @click="addNoticeTo5()">确 定</el-button>
				<el-button type="primary" v-if="tableDataLoadingT" v-loading="tableDataLoadingT">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 添加弹框 -->
		<el-dialog title="添加" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;display: flex;" v-if="classify!=1">
				<span style="width: 200px;display: inline-block;text-align: right;">PC端图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="imageUrl" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="imageUrl" :src="imageUrl" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;display: flex;" v-if="classify!=1">
				<span style="width: 200px;display: inline-block;text-align: right;">移动端图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="phoneImageUrl" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess3">
						<img v-if="phoneImageUrl" :src="phoneImageUrl" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">PC链接：</span>
				<el-input style="width:50%;" v-model="url" placeholder="请输入PC链接"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">移动链接：</span>
				<el-input style="width:50%;" v-model="phoneUrl" placeholder="请输入移动链接"></el-input>
			</div>
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input style="width:50%;" v-model="name" placeholder="请输入名称"></el-input>
			</div>
			<!-- 1文章 2分类 3图片 4分类图 5文字图 -->
			<div style="margin-bottom: 10px;" v-if="classify==1">
				<span style="width: 200px;display: inline-block;text-align: right;">内容类型：</span>
				<el-radio-group v-model="wordType">
					<el-radio :label="1">文章</el-radio>
					<el-radio :label="2">分类</el-radio>
					<el-radio :label="3">图片</el-radio>
					<el-radio :label="4">分类图</el-radio>
					<el-radio :label="5">文字图</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;" v-if="classify==1">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" type="number" :min="0" placeholder="请输入排序"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">备注：</span>
				<el-input style="width:50%;" v-model="describes" placeholder="请输入描述"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" v-if="!tableDataLoadingT" @click="addNoticeTo()">确 定</el-button>
				<el-button type="primary" v-if="tableDataLoadingT" v-loading="tableDataLoadingT">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 修改弹框 -->
		<el-dialog title="修改" :visible.sync="dialogFormVisible1" center>
			<el-form :model="form">
				<el-form-item label="图片：" :label-width="formLabelWidth">
					<div
						style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
						<el-upload class="avatar-uploader" v-model="form.imageUrl"
							:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
							:on-success="handleAvatarSuccess2">
							<img v-if="form.imageUrl" :src="form.imageUrl" class="avatar"
								style="border-radius: 6px;width: 148px;height: 148px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon"></i>
						</el-upload>
					</div>
				</el-form-item>
				<el-form-item label="图片：" :label-width="formLabelWidth">
					<div
						style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
						<el-upload class="avatar-uploader" v-model="form.phoneImageUrl"
							:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
							:on-success="handleAvatarSuccess4">
							<img v-if="form.phoneImageUrl" :src="form.phoneImageUrl" class="avatar"
								style="border-radius: 6px;width: 148px;height: 148px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon"></i>
						</el-upload>
					</div>
				</el-form-item>
				
				<el-form-item label="名称：" :label-width="formLabelWidth">
					<el-input v-model="form.name" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="名称：" :label-width="formLabelWidth" v-if="classify==1">
					<el-radio-group v-model="form.wordType">
						<el-radio :label="1">文章</el-radio>
						<el-radio :label="2">分类</el-radio>
						<el-radio :label="3">图片</el-radio>
						<el-radio :label="4">分类图</el-radio>
						<el-radio :label="5">文字图</el-radio>
					</el-radio-group>
				</el-form-item>

				<el-form-item label="PC链接：" :label-width="formLabelWidth">
					<el-input v-model="form.url" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="移动链接：" :label-width="formLabelWidth">
					<el-input v-model="form.phoneUrl" style="width:65%;"></el-input>
				</el-form-item>
				
				<el-form-item label="排序：" :label-width="formLabelWidth" v-if="classify==1">
					<el-input v-model="form.sort" type="number" :min="0" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="备注：" :label-width="formLabelWidth">
					<el-input v-model="form.describes" style="width:65%;"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" v-if="!tableDataLoadingT" @click="amendNoticeTo()">确 定</el-button>
				<el-button type="primary" v-if="tableDataLoadingT" v-loading="tableDataLoadingT">确 定</el-button>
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
				classify: 3,
				openValue: 1,
				closeValue: 2,
				name: '',
				imageUrl: '',
				phoneImageUrl:'',
				url: '',
				phoneUrl:'',
				sort: '',
				wordType: '',
				state: -1,
				describes: '',
				activeName: 'first',
				dialogFormVisible: false,
				dialogFormVisible1: false,
				
				dialogFormVisible5: false,
				tableDataLoading: true,
				formLabelWidth: '200px',
				tableData: [],
				checkBoxData: [], //多选框选择的值
				info: {
					stockDate: this.getNowTime(), //日期
				},
				
				form: {
					id: '',
					name: '',
					imageUrl: '',
					phoneImageUrl:'',
					url: '',
					phoneUrl:'',
					classify: '',
					createTime: '',
					sort: '',
					state: '',
					describes: '',
					wordType: '',


				},
				tableDataLoadingT: false,
			}
		},
		methods: {
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				var hh = now.getHours() < 10 ? '0' + now.getHours() : now.getHours()
				var mm = now.getMinutes() < 10 ? '0' + now.getMinutes() : now.getMinutes()
				var ss = now.getSeconds() < 10 ? '0' + now.getSeconds() : now.getSeconds()
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			// tabs切换
			handleClick(tab, event) {
				if (tab._props.label == '首页分类') {
					this.page = 1
					this.limit = 10
					this.classify = 1
					this.dataSelect()
				}
				if (tab._props.label == '首页轮播图') {
					this.page = 1
					this.limit = 10
					this.classify = 2
					this.dataSelect()
				}

				if (tab._props.label == '首页渠道配置') {
					this.page = 1
					this.limit = 10
					this.classify = 3
					this.dataSelect()
				}


			},
			//上传成功
			handleAvatarSuccess(file) {
				this.imageUrl = file.data
			},
			handleAvatarSuccess2(file2) {
				this.form.imageUrl = file2.data
				console.log('file2.data', file2.data)
			},
			handleAvatarSuccess3(file) {
				this.phoneImageUrl = file.data
			},
			handleAvatarSuccess4(file2) {
				this.form.phoneImageUrl = file2.data
				console.log('file2.data', file2.data)
			},
			
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			
			// 是否启用
			change(val, row) {
				this.$http({
					url: this.$http.adornUrl(`banner/updateBannerStateById?id=${row.id}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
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
			//添加banner图
			addNotice() {
				this.imageUrl = ''
				this.phoneImageUrl = ''
				this.state = ''
				this.url = ''
				this.phoneUrl = ''
				this.name = ''
				this.describes = ''
				this.wordType = ''
				this.sort = ''
				this.dialogFormVisible = true
			},
			// 添加banner图
			addNoticeTo() {
				this.tableDataLoadingT = true
				// if (this.imageUrl == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请上传图片',
				// 		type: 'warning'
				// 	})
				// 	return this.tableDataLoadingT = false
				// }
				if (this.name == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入名称',
						type: 'warning'
					})
					return this.tableDataLoadingT = false
				}

				// this.classify = 1
				this.$http({
					url: this.$http.adornUrl('banner/insertBanner'),
					method: 'post',
					data: this.$http.adornData({
						'classify': this.classify,
						'imageUrl': this.imageUrl,
						'state': this.state,
						'url': this.url,
						'name': this.name,
						'describes': this.describes,
						'sort': this.sort,
						'wordType': this.wordType,
						'phoneImageUrl':this.phoneImageUrl,
						'phoneUrl':this.phoneUrl,
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.tableDataLoadingT = false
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
			// 修改
			amendBanner(index, rows) {
				this.dialogFormVisible1 = true
				this.form.id = rows.id
				this.form.imageUrl = rows.imageUrl
				this.form.phoneImageUrl = rows.phoneImageUrl
				this.form.url = rows.url
				this.form.phoneUrl = rows.phoneUrl
				this.form.sort = rows.sort
				this.form.state = rows.state
				this.form.name = rows.name
				this.form.describes = rows.describes
				this.form.wordType = rows.wordType
			},
			// 修改
			amendNoticeTo() {
				this.tableDataLoadingT = true
				this.$http({
					url: this.$http.adornUrl(
						'banner/updateBannerById'
					),
					method: 'post',
					data: this.$http.adornData({
						'id': this.form.id,
						'createTime': this.info.stockDate,
						'imageUrl': this.form.imageUrl,
						'phoneImageUrl':this.form.phoneImageUrl,
						'url': this.form.url,
						'state': this.form.state,
						'sort': this.form.sort,
						'name': this.form.name,
						'describes': this.form.describes,
						'wordType': this.form.wordType,
						'phoneUrl':this.form.phoneUrl,
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible1 = false
					this.tableDataLoadingT = false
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
			// 删除banner图
			deletes(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`banner/deleteBannerById?ids=${delid}`),
						method: 'get',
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
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('banner/selectBannerPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': this.state,
						'classify': this.classify,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data
						this.tableData = returnData
					}

				})
			},
			
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.home-channel-page {
	overflow-x: hidden;
}

.home-channel-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.home-channel-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.home-channel-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.home-channel-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.home-channel-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.home-channel-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.home-channel-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.home-channel-page__toolbar {
	display: flex;
	justify-content: flex-end;
	margin-bottom: 12px;
}

.home-channel-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.home-channel-page__thumb {
	object-fit: cover;
	border-radius: 4px;
}

.home-channel-page__status-hidden {
	color: #f56c6c;
}

.home-channel-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.home-channel-page >>> .el-table td,
.home-channel-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.home-channel-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.home-channel-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.customWidth {
	width: 80% !important;
}
</style>