<template>
	<div class="message-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">消息中心</span>
			<h1 class="message-page__title">消息中心</h1>
			<p class="message-page__desc">查看用户反馈信息，了解联系方式与反馈内容</p>
		</div>

		<div class="message-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="用户反馈" name="first">
					<div class="nf-table-card message-page__table-card">
						<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
							<el-table-column prop="id" label="编号" width="80">
							</el-table-column>
							<el-table-column prop="title" label="联系方式">
							</el-table-column>
							<el-table-column prop="content" label="内容">
							</el-table-column>
							<el-table-column prop="createAt" label="创建时间" width="160">
							</el-table-column>
						</el-table>
						<div class="message-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[5, 10, 20, 50, 100]" :page-size="limit" :current-page="page"
								layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>
		<!-- <el-tab-pane label="用户消息" name="fourth">
			<div style="float: right;margin-right:2%;">
				<el-button style='margin: 10px 0;' :disabled="!isAuth('message:push')" size="mini" type="primary"
					icon="document" @click="magNotice">消息推送</el-button>
				<el-button style='margin: 10px 0;' :disabled="!isAuth('message:push')" size="mini" type="danger"
					icon="document" @click="magNoticeDx">短信推送</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="tableData.list">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户名称">
				</el-table-column>
				<el-table-column prop="title" label="消息标题">
				</el-table-column>
				<el-table-column prop="content" label="消息内容">
				</el-table-column>
				<el-table-column prop="createAt" label="创建时间">
				</el-table-column>
				<el-table-column label="操作">
					<template slot-scope="scope">
						<el-button size="mini" style="color: #ff3530;background: #fff;border: none;" type="primary"
							:disabled="!isAuth('userList:viewDetails')" @click="updataDetails(scope.row.userId)">
							用户详情
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 20, 50, 100]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</el-tab-pane> -->
		<!-- <el-tab-pane label="订单消息" name="fiveth">
			<div style="float: right;margin-right:2%;">
				<el-button style='margin: 10px 0;' :disabled="!isAuth('message:push')" size="mini" type="primary"
					icon="document" @click="magNotice">消息推送</el-button>
				<el-button style='margin: 10px 0;' :disabled="!isAuth('message:push')" size="mini" type="danger"
					icon="document" @click="magNoticeDx">短信推送</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="tableData.list">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户名称">
				</el-table-column>
				<el-table-column prop="title" label="消息标题">
				</el-table-column>
				<el-table-column prop="content" label="消息内容">
				</el-table-column>
				<el-table-column prop="createAt" label="创建时间">
				</el-table-column>
				<el-table-column label="操作">
					<template slot-scope="scope">
						<el-button size="mini" style="color: #ff3530;background: #fff;border: none;" type="primary"
							:disabled="!isAuth('userList:viewDetails')" @click="updataDetails(scope.row.userId)">
							用户详情
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 20, 50, 100]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</el-tab-pane> -->
		
		<!-- <el-tab-pane label="消息推送" name="seventh">
			<div style="float: right;margin-right:2%;">
				<el-button style='margin: 10px 0;' :disabled="!isAuth('message:push')" size="mini" type="primary"
					icon="document" @click="magNotice">消息推送</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="tableData.list">
				<el-table-column fixed prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户名称">
				</el-table-column>
				<el-table-column prop="title" label="消息标题">
				</el-table-column>
				<el-table-column prop="content" label="消息内容" width="280">
				</el-table-column>
				<el-table-column prop="createAt" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" width="120">
					<template slot-scope="scope">
						<el-button size="mini" style="color: #ff3530;background: #fff;border: none;" type="primary"
							:disabled="!isAuth('userList:viewDetails')" @click="updataDetails(scope.row.userId)">
							用户详情
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 20, 50, 100]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</el-tab-pane> -->
		<!-- <el-tab-pane label="公告中心" name="gonggao">
			<div style="float: right;margin-right:2%;">
				<el-button style="margin: 10px 0;" :disabled="!isAuth('message:add')" size="mini" type="primary"
					icon="document" @click="addNotice">添加公告</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="tableData.list">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="title" label="标题">
				</el-table-column>
				<el-table-column prop="url" label="链接">
				</el-table-column>
				<el-table-column prop="type" label="类型">
					<template slot-scope="scope">
						<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.type === 'url' ">链接</span>
						<span style="color: #ff3530;cursor: pointer;" v-if="scope.row.type === 'word' ">文本</span>
					</template>
				</el-table-column>
				<el-table-column prop="createAt" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('message:update')"
							@click="updates(scope.$index, scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('message:delete')"
							@click="deletes(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
			<el-dialog title="添加公告" :visible.sync="dialogFormVisible" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">标题：</span>
					<el-input style="width:50%;" v-model="title" placeholder="请输入公告标题"></el-input>
				</div>
				
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">类型：</span>
					<el-select v-model="type" placeholder="请选择公告类型" style="width:50%;">
						<el-option v-for="item in types" :key="item.value" :label="item.label" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">链接：</span>
					<el-input style="width: 50%;" v-model="url" placeholder="请输入公告链接"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible = false">取 消</el-button>
					<el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
				</div>
			</el-dialog>
			<el-dialog title="修改" :visible.sync="dialogFormVisible1" center>
				<el-form :model="form">
					<el-form-item label="标题：" :label-width="formLabelWidth">
						<el-input v-model="form.title" style="width:65%;"></el-input>
					</el-form-item>
					
					<el-form-item label="类型：" :label-width="formLabelWidth">
						<el-select v-model="form.type" placeholder="请选择类型" style="width:65%;">
							<el-option v-for="item in types" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item label="链接：" :label-width="formLabelWidth">
						<el-input v-model="form.url" style="width:65%;"></el-input>
					</el-form-item>
				</el-form>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible1 = false">取 消</el-button>
					<el-button type="primary" @click="amendNoticeTo()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tab-pane> -->
			</el-tabs>
		</div>

		<!-- 消息推送 -->
		<el-dialog title="消息推送" :visible.sync="dialogFormVisible2" center>
			<div style="margin-bottom: 10px;" v-if="state==6">
				<span style="width: 200px;display: inline-block;text-align: right;">选择：</span>
				<el-select v-model="flag" placeholder="请选择类型" style="width:50%">
					<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin-bottom: 10px;" v-if="flag==1">
				<span style="width: 200px;display: inline-block;text-align: right;">用户手机号：</span>
				<el-input style="width: 50%;" v-model="phone" placeholder="请输入用户手机号"></el-input>
			</div>
			<div style="margin-bottom: 10px;" v-if="state==6">
				<span style="width: 200px;display: inline-block;text-align: right;">消息标题：</span>
				<span>官网公告</span>
			</div>
			<div style="margin-bottom: 10px;" v-else>
				<span style="width: 200px;display: inline-block;text-align: right;">消息标题：</span>
				<el-input style="width: 50%;" v-model="title" placeholder="请输入消息标题"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -65px;">消息内容：</span>
				<el-input style="width: 50%;" type="textarea" rows="4" v-model="content" placeholder="请输入消息内容">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="magNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- <el-dialog title="投诉处理" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
				<el-radio-group v-model="radio">
					<el-radio :label="0">通过</el-radio>
					<el-radio :label="1">驳回</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;" v-if="radio===1">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">驳回理由：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入驳回理由">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;" v-if="radio===0">
				<span style="width: 200px;display: inline-block;text-align: right;">处理结果：</span>
				<el-radio-group v-model="clStatus">
					<el-radio :label="0">封号</el-radio>
					<el-radio :label="1" v-if="platform==3||platform==4">删除</el-radio>
					<el-radio :label="2">其他</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;" v-if="clStatus===2">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">处理说明：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入处理说明">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog> -->
		<!-- 短信推送 -->
		<el-dialog title="短信推送" :visible.sync="dialogFormVisibleDx" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">用户手机号：</span>
				<el-input style="width: 50%;" v-model="phone" placeholder="请输入用户手机号"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">短信标题：</span>
				<span v-if="state==4">您好，您有一个订单请尽快处理</span>
				<span v-if="state==5||state==3">您好，您的账号存在违规</span>
				<!-- <el-input style="width: 50%;" v-model="title" placeholder="请输入消息标题"></el-input> -->
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -65px;">原因：</span>
				<el-input style="width: 50%;" type="textarea" rows="4" v-model="content" placeholder="请输入原因"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleDx = false">取 消</el-button>
				<el-button type="primary" @click="magNoticeToDx()">确 定</el-button>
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
				state: 2,
				url: '',
				title: '',
				type: '',
				id: '',
				types: [{
						value: 'word',
						label: '文字'
					},
					{
						value: 'url',
						label: '链接'
					}
				],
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
				platformList: [{
						id: '',
						name: '全部'
					},
					{
						id: 1,
						name: '聊天投诉'
					},
					{
						id: 2,
						name: '用户投诉'
					},
					{
						id: 3,
						name: '动态投诉'
					},
					{
						id: 4,
						name: '服务投诉'
					}
				],
				dialogFormVisibleDx: false,

			}
		},
		methods: {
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
				if (tab._props.label == '用户反馈') {
					this.page = 1
					this.limit = 10
					this.state = 2
					this.platform1 = ''
					this.dataSelect()
				}
				if (tab._props.label == '公告中心') {
					this.page = 1
					this.limit = 5
					this.state = 1
					this.dataSelect()
				}
				if (tab._props.label == '用户消息') {
					this.page = 1
					this.limit = 5
					this.state = 5
					this.dataSelect()
				}
				if (tab._props.label == '订单消息') {
					this.page = 1
					this.limit = 5
					this.state = 4
					this.dataSelect()
				}
				if (tab._props.label == '消息推送') {
					this.page = 1
					this.limit = 5
					this.state = 8
					this.dataSelect()
				}
				
				if (tab._props.label == '官方公告') {
					this.page = 1
					this.limit = 5
					this.state = 6
					this.dataSelect()
				}
				

			},
			// 消息推送
			magNotice() {
				this.title = ''
				this.content = ''
				this.phone = ''
				this.flag = 1
				this.dialogFormVisible2 = true
			},
			// 消息推送
			magNoticeTo() {
				if (this.state == 6) {
					this.title = '官方公告'
					if (this.flag == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请选择类型',
							type: 'warning'
						});
						return
					}

				}

				if (this.title == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入标题',
						type: 'warning'
					});
					return
				}
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入内容',
						type: 'warning'
					});
					return
				}
				if (this.flag == 1) {
					if (this.phone == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入用户手机号',
							type: 'warning'
						});
						return
					}
				}
				if (this.state == 3) {
					var state = 5
				} else {
					var state = this.state
				}
				this.$http({
					url: this.$http.adornUrl('cash/sendMsg'),
					method: 'get',
					params: this.$http.adornParams({
						'title': this.title,
						'content': this.content,
						'phone': this.phone,
						'flag': this.flag,
						'state': state,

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

								this.dialogFormVisible2 = false
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.title = ''
								this.content = ''
								this.phone = ''
								this.flag = 1
								this.dataSelect()
							}
						})
					}
				})
				// }
				// if (this.flag == 2) {
				// 	this.$http({
				// 		url: this.$http.adornUrl('cash/sendMsg'),
				// 		method: 'get',
				// 		params: this.$http.adornParams({
				// 			'title': this.title,
				// 			'content': this.content,
				// 			'flag': this.flag,
				// 			'state': this.state,
				// 		})
				// 	}).then(({
				// 		data
				// 	}) => {

				// 		if (data.code == 0) {
				// 			this.$message({
				// 				message: '操作成功',
				// 				type: 'success',
				// 				duration: 1500,
				// 				onClose: () => {
				// 					this.title = ''
				// 					this.content = ''
				// 					this.flag = ''
				// 					this.dialogFormVisible2 = false
				// 					this.dataSelect()
				// 				}
				// 			})
				// 		}else{
				// 			this.$message({
				// 				message: data.msg,
				// 				type: 'error',
				// 				duration: 1500,
				// 				onClose: () => {
				// 					this.title = ''
				// 					this.content = ''
				// 					this.phone = ''
				// 					this.flag = ''
				// 					this.dataSelect()
				// 				}
				// 			})
				// 		}
				// 	})
				// }
			},
			// 短信推送
			magNoticeDx() {
				console.log('this.state', this.state)
				this.dialogFormVisibleDx = true
			},
			// 短信推送
			magNoticeToDx() {


				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入内容',
						type: 'warning'
					});
					return
				}
				if (this.phone == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入用户手机号',
						type: 'warning'
					});
					return
				}
				if (this.state == 4) {
					var states = 'orders'
				}
				if (this.state == 5 || this.state == 3) {
					var states = 'weiGui'
				}
				this.$http({
					url: this.$http.adornUrl('cash/sendSms'),
					method: 'post',
					params: this.$http.adornParams({
						'content': this.content,
						'phone': this.phone,
						'state': states,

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
								this.title = ''
								this.content = ''
								this.phone = ''
								this.flag = ''
								this.dialogFormVisibleDx = false
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {}
						})
					}
				})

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
						'platform': this.platform1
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
					for (var i in data.data.list) {
						if (data.data.list[i].image) {
							data.data.list[i].image = data.data.list[i].image.split(',')
						}

					}

					let returnData = data.data;
					this.tableData = returnData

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
				this.dataSelect()
			},
			// 添加公告弹框
			addNotice() {
				this.url = ''
				this.title = ''
				this.type = ''
				this.dialogFormVisible = true
			},
			// 添加公告
			releasNoticeTo() {
				if (this.title == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入公告标题',
						type: 'warning'
					})
					return
				}
			
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择公告类型',
						type: 'warning'
					})
					return
				}
				if (this.type == 'url') {
					if (this.url == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入公告链接',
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
						'url': this.url,
						'title': this.title,
						'type': this.type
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
							this.dataSelect()
						}
					})
				})
			},
			// 修改弹框
			updates(index, rows) {
				this.form.state = rows.state
				this.dialogFormVisible1 = true
				this.form.id = rows.id
				this.form.title = rows.title
				this.form.url = rows.url
				this.form.type = rows.type
			},
			// 修改商品类别
			amendNoticeTo() {
				if (this.form.title == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入公告标题',
						type: 'warning'
					})
					return
				}
			
				if (this.form.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择公告类型',
						type: 'warning'
					})
					return
				}
				if (this.form.type == 'url') {
					if (this.form.url == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入公告链接',
							type: 'warning'
						})
						return
					}
				}
				this.$http({
					url: this.$http.adornUrl('message/update'),
					method: 'post',
					data: this.$http.adornData({
						'id': this.form.id,
						'state': this.form.state,
						'title': this.form.title,
						'url': this.form.url,
						'type': this.form.type,
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible1 = false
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
						url: this.$http.adornUrl2(`/message/delete/${this.id}`),
						method: 'get',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.name = ''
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
	};
</script>

<style scoped>
.message-page {
	overflow-x: hidden;
}

.message-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.message-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.message-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.message-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.message-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.message-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.message-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.message-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.message-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.message-page >>> .el-table td,
.message-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.message-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.message-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}
</style>