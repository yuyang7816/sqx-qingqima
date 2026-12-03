<template>
	<div class="chat-record-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">AI管理</span>
			<h1 class="chat-record-page__title">AI聊天记录</h1>
			<p class="chat-record-page__desc">查看与管理 AI 问答记录，支持按用户昵称、问题与答案筛选，可设置热搜与排序</p>
		</div>

		<div class="nf-filter-card">
			<div class="chat-record-page__filter-header">筛选条件</div>
			<div class="chat-record-page__filter-body">
				<div class="chat-record-page__filter-item">
					<span class="chat-record-page__filter-label">用户昵称</span>
					<el-input
						class="chat-record-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入用户昵称"
						v-model="nickName"
					></el-input>
				</div>
				<div class="chat-record-page__filter-item">
					<span class="chat-record-page__filter-label">问题</span>
					<el-input
						class="chat-record-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入问题"
						v-model="prompt"
					></el-input>
				</div>
				<div class="chat-record-page__filter-item">
					<span class="chat-record-page__filter-label">答案</span>
					<el-input
						class="chat-record-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入答案"
						v-model="answer"
					></el-input>
				</div>
				<div class="chat-record-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button size="small" type="primary" icon="el-icon-plus" @click="addBtn()">添加</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card chat-record-page__table-card">
		<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
			<el-table-column fixed prop="chatId" label="id" width="80">
			</el-table-column>
			<el-table-column prop="nickName" label="用户昵称" width="150">
				<template slot-scope="scope">
					<div
						class="chat-record-page__link"
						v-if="scope.row.userEntity"
						@click="updates(scope.row.userId)"
					>
						{{ scope.row.userEntity.nickName ? scope.row.userEntity.nickName : '未绑定' }}
					</div>
				</template>
			</el-table-column>
			<el-table-column prop="picture" label="用户头像" width="80">
				<template slot-scope="scope">
					<div v-if="scope.row.userEntity && scope.row.userEntity.avatar">
						<el-popover placement="top-start" title="" trigger="hover">
							<img style="width: 50px; height: 50px" :src="scope.row.userEntity.avatar" alt=""
								slot="reference">
							<img style="width: 200px; height: 200px" :src="scope.row.userEntity.avatar" alt="">
						</el-popover>
					</div>
					<div v-else>
						暂无图片
					</div>
				</template>
			</el-table-column>
			
			<el-table-column prop="messageType" label="类型" width="80">
				<template slot-scope="scope">
					<span v-if="scope.row.messageType==1">文本</span>
					<span v-if="scope.row.messageType==2">图片</span>
					<span v-if="scope.row.messageType==3">语音</span>
				</template>
			</el-table-column>
			<el-table-column prop="prompt" label="问题" width="300">
				<template slot-scope="scope">
					<div class="chat-record-page__cell-wrap">
						<el-popover placement="top-start" title="" trigger="hover" v-if="scope.row.userMessageType==1">
							<div class="chat-record-page__cell-clamp" slot="reference">{{ scope.row.prompt }}</div>
							<div class="chat-record-page__popover-content">{{ scope.row.prompt }}</div>
						</el-popover>
						<span
							class="chat-record-page__copy-btn"
							@click="copys(scope.row.prompt)"
							v-if="scope.row.userMessageType==1"
						>
							<icon-svg name="peizhi" class="el-icon-document-copy"></icon-svg>
						</span>
						<div  v-if="scope.row.userMessageType==2">
							<audio  style="width: 280px;height: 40px;"
								:src="scope.row.prompt" type="audio/wav" controls="controls"></audio>
						</div>
						
					</div>
				</template>
			</el-table-column>
			<el-table-column prop="answer" label="答案" width="300">
				<template slot-scope="scope">
					<div class="chat-record-page__cell-wrap">
						<div v-if="scope.row.messageType==1">
							<div>
								<el-popover placement="top-start" title="" trigger="hover">
									<div class="chat-record-page__cell-clamp" slot="reference">{{ scope.row.answer }}</div>
									<div class="chat-record-page__popover-content chat-record-page__popover-content--wide">
										{{ scope.row.answer }}
									</div>
								</el-popover>
							</div>
							<span class="chat-record-page__copy-btn" @click="copys(scope.row.answer)">
								<icon-svg name="peizhi" class="el-icon-document-copy"></icon-svg>
							</span>
						</div>
						<div v-if="scope.row.messageType==3"><!-- v-if="scope.row.voiceIntroduce!=''&&scope.row.voiceIntroduce!=null" -->
							<audio  style="width: 280px;height: 40px;"
								:src="scope.row.answer" type="audio/wav" controls="controls"></audio>
						</div>
						<!-- <div v-if="scope.row.messageType==2">
							<div>
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.answer" alt=""
										slot="reference">
									<img style="width: 400px; height: 400px" :src="scope.row.answer" alt="">
								</el-popover>
							</div>
						</div> -->
					</div>
					
				</template>
			</el-table-column>
			<el-table-column prop="answer" label="图片" width="100">
				<template slot-scope="scope">
					<div>
						<div v-if="scope.row.messageType==2">
							<div>
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.answer" alt=""
										slot="reference">
									<img style="width: 400px; height: 400px" :src="scope.row.answer" alt="">
								</el-popover>
							</div>
						</div>
					</div>
					
				</template>
			</el-table-column>
			<el-table-column prop="sort" label="排序" width="160">
				<template slot-scope="scope">
					<el-input-number size="mini" v-model="scope.row.sort" @change="sortUpdate(scope.row)"></el-input-number>
				</template>
				
			</el-table-column>
			<el-table-column prop="good" label="是否热搜" width="80">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.good" @change="change(scope.row.good,scope.row)"
						:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
						inactive-color="#ff4949">
					</el-switch>
				</template>
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="160">
			</el-table-column>
			<el-table-column label="操作" width="170">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" icon="document" @click="addBtn(scope.row)">修改</el-button>
					<el-button
						size="mini"
						type="danger"
						:disabled="!isAuth('chatRecord:delete')"
						@click="deleteStair(scope.row)"
					>删除</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div class="chat-record-page__pagination">
			<el-pagination
				@size-change="handleSizeChange"
				@current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 40]"
				:page-size="limit"
				:current-page="page"
				layout="total,sizes, prev, pager, next"
				:total="tableData.total"
			></el-pagination>
		</div>
		</div>
		<!-- 添加、修改弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisibleOpen" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">用户昵称：</span>
				<el-input style="width: 50%;" v-model="nickNames"  @focus="userselect" type="text" placeholder="请选择用户"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">类型：</span>
				<el-radio-group v-model="fromDatas.messageType">
				    <el-radio :label="1">文本</el-radio>
				    <el-radio :label="2">图片</el-radio>
					<el-radio :label="3">语音</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">问题：</span>
				<el-input style="width: 50%;" v-model="fromDatas.prompt" type="textarea" :rows="3" placeholder="请输入问题"></el-input>
			</div>
			<div style="margin-bottom: 10px;" v-if="fromDatas.messageType==1">
				<span style="width: 200px;display: inline-block;text-align: right;">答案：</span>
				<el-input style="width: 50%;" v-model="fromDatas.answer" type="textarea" :rows="4" placeholder="请输入答案"></el-input>
			</div>
			<div style="margin-bottom: 10px;" v-if="fromDatas.messageType==2">
				<span style="width: 200px;display: inline-block;text-align: right;">答案：</span>
				<div style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;display: inline-block;">
					<!-- <el-input v-model="form.value" style="width:65%;"></el-input> -->
					<el-upload class="avatar-uploader" v-model="fromDatas.answer"
						:action="$http.adornUrl('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess1">
						<img v-if="fromDatas.answer" :src="fromDatas.answer" class="avatar" style="width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;" v-if="fromDatas.messageType==3">
				<span style="width: 200px;display: inline-block;text-align: right;">答案：</span>
				<!-- <el-input v-model="fromDatas.answer" style="width:50%;"></el-input> -->
				<audio  style="width: 280px;height: 40px;position: relative;top: 14px;" v-if="fromDatas.answer"
					:src="fromDatas.answer" type="audio/wav" controls="controls"></audio>
				<div style="display: inline-block;">
					
					<el-upload class="avatar-uploader" v-model="fromDatas.answer"
						:action="$http.adornUrl('alioss/upload')" :show-file-list="false"
						:on-success="handleSuccess" :before-upload="beforeAvatarUpload"
						:on-progress="handlePreview">
						<el-button size="small" type="primary" v-loading="tableDataLoading3">点击上传</el-button>
						<!-- <img v-if="fromDatas.answer" :src="fromDatas.answer" class="avatar" style="width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i> -->
					</el-upload>
				</div>
			</div>
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否热搜：</span>
				<el-radio-group v-model="fromDatas.good">
				    <el-radio :label="1">是</el-radio>
				    <el-radio :label="2">否</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="fromDatas.sort" type="number" min="0" placeholder="请输入排序"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleOpen = false">取 消</el-button>
				<el-button type="primary" @click="phoneNoticeToOpen()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center width="80%">
			<div style="margin:2% 0;display: inline-block;">
				<div style="margin:5px;display: inline-block;">
					<span>手机号:</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
					v-model="phoneU"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>昵称:</span>
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
					v-model="nickNameU"></el-input>
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>邀请码:</span>
					<el-input style="width: 150px;" @keydown.enter.native="userclick" placeholder="请输入邀请码"
						v-model="invitationCodeU">
					</el-input>
				</div>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclose">
					重置
				</el-button>
			</div>
			<el-table  v-loading="tableDataLoading4" :data="userIds.records">
				<el-table-column prop="userId" width="80" label="编号">
				</el-table-column>
				<el-table-column prop="nickName" width="220" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.nickName ? scope.row.nickName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" width="220" label="手机号">
					<template slot-scope="scope">
						<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="invitationCode"  label="邀请码">
				</el-table-column>
				<el-table-column prop="createTime" width="220" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="120">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="confirm(scope.row)">确定
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.total">
				</el-pagination>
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
				userId: '',
				nickName: '',
				tableDataLoading: false,
				tableData: {},
				answer: '',
				prompt: '',
				openValue:1,
				closeValue:2,
				good:'',
				classifyStates: [{
						label: '全部',
						value: ''
					},
					{
						label: '是',
						value: 1
					},
					{
						label: '否',
						value: 2
					}
				],
				fromDatas:{
					chatId:'',
					userId:'',
					prompt:'',
					answer:'',
					messageType:1,
					good:'',
					sort:1,
				},
				nickNames:'',
				titles:'',
				dialogFormVisibleOpen:false,
				nickNameU: '',
				
				dialogFormVisible3:false,
				tableDataLoading3:false,
				tableDataLoading4:false,
				nickNameU: '',
				userIds: {}, //用户列表
				pageU:1,
				limitU:10,
				phoneU:'',
				invitationCodeU:'',
				phone:'',
				messageTypeT:'',
				messageStates:[
					{
							label: '全部',
							value: ''
						},
						{
							label: '文本',
							value: 1
						},
						{
							label: '图片',
							value: 2
						},
						{
							label: '语音',
							value: 3
						}
				],
				
			}
		},
		methods: {
			// 复制
			copys(number) {
				var _this = this
				_this.$copyText(number).then(function(e) {
					_this.$message({
						message: '复制成功',
						type: 'success'
					});
				}, function(e) {
					_this.$message.error('复制失败');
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
			handleSizeChange2(val) {
				this.limitU = val
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.pageU = val
				this.userClass()
			},
			// 用户详情跳转
			updates(userid) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userid
					}
				})
			},
			// 查询
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.nickName = ''
				this.answer = ''
				this.prompt = ''
				this.good = ''
				this.messageTypeT = ''
				this.dataSelect()
			},
			// 获取聊天会话列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/question/getChatList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'nickName': this.nickName,
						'prompt': this.prompt,
						'answer': this.answer,
						'good':this.good,
						'messageType':this.messageTypeT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
					if (this.page > 1) {
					if (data.data.records.length == 0) {
						this.page = this.page-1
							this.dataSelect()
						}
					}

				})
			},
			//删除
			deleteStair(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/question/deleteChat'),
						method: 'post',
						params: this.$http.adornParams({
							'chatId': row.chatId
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
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}

					})
				}).catch(() => {})
			},
			// 是否热搜
			change(val, row) {
				this.$http({
					url: this.$http.adornUrl('admin/question/updateChat'),
					method: 'post',
					data: this.$http.adornData({
						'chatId':row.chatId,
						'good':val
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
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
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
					
				})
			},
			// 添加/修改 弹框
			addBtn(row){
				if(row){
					this.titles = '修改'
					this.fromDatas.chatId = row.chatId
					this.fromDatas.userId = row.userId
					this.fromDatas.prompt = row.prompt
					this.fromDatas.answer = row.answer
					this.fromDatas.messageType = row.messageType
					this.fromDatas.good = row.good
					this.fromDatas.sort = row.sort
					this.nickNames = row.userEntity.nickName
				}else{
					this.titles = '添加'
					this.fromDatas.chatId = ''
					this.fromDatas.userId = ''
					this.fromDatas.prompt = ''
					this.fromDatas.answer = ''
					this.fromDatas.messageType = 1
					this.fromDatas.good = ''
					this.nickNames = ''
					this.fromDatas.sort = 1
				}
				this.dialogFormVisibleOpen = true
			},
			// 确认添加/修改
			phoneNoticeToOpen(){
				if (this.fromDatas.userId === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择用户',
						type: 'warning'
					})
					return
				}
				if (this.fromDatas.prompt == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入问题',
						type: 'warning'
					})
					return
				}
				
				if (this.fromDatas.messageType == 1) {
					if (this.fromDatas.answer == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入答案',
							type: 'warning'
						})
						return
					}
					
				}
				if (this.fromDatas.messageType == 2) {
					if (this.fromDatas.answer == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请上传图片',
							type: 'warning'
						})
						return
					}
					
				}
				if (this.fromDatas.messageType == 3) {
					if (this.fromDatas.answer == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请上传语音',
							type: 'warning'
						})
						return
					}
					
				}
				if (this.fromDatas.good == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择是否热搜',
						type: 'warning'
					})
					return
				}
				if (this.fromDatas.sort === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入排序',
						type: 'warning'
					})
					return
				}
				
				if(this.titles == '添加'){
					var url = 'admin/question/saveChat'
				}else{
					var url = 'admin/question/updateChat'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData(this.fromDatas)
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisibleOpen = false
								this.dataSelect()
							}
						})
					}else{
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
					
				})
			},
			handleAvatarSuccess1(file, fileList) {
				this.fromDatas.answer = file.data
			},
			// 获取用户列表弹框
			userselect() {
				this.dialogFormVisible3 = true
				
				this.userClass()
			},
			// 获取用户列表
			userClass() {
				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.limitU,
						'userType': '',
						'phone': this.phoneU,
						'nickName': this.nickNameU,
						'invitationCode': this.invitationCodeU,
						'platform': '',
					})
					
					
				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 查询用户列表
			userclick() {
				this.page = 1
				this.userClass()
			},
			// 重置用户列表数据
			userclose() {
				this.phoneU = ''
				this.nickNameU = ''
				this.invitationCodeU = ''
				this.userClass()
			},
			// 确定用户
			confirm(row) {
				this.fromDatas.userId = row.userId
				this.nickNames = row.nickName
				this.dialogFormVisible3 = false
			},
			handleSuccess(file) {
				console.log(file)
				this.fromDatas.answer = file.data;
				console.log(file.data, this.voiceIntroduce)
				this.tableDataLoading3 = false
			},
			handlePreview(file) {
				this.tableDataLoading3 = true
			},
			// 验证只能上传音频
			beforeAvatarUpload(file) {
				var testmsg = file.name.substring(file.name.lastIndexOf('.') + 1)
				const extension = testmsg === 'mp3'
				if (!extension) {
					this.$message({
						message: "上传文件只能是mp3格式！",
						type: 'error'
					})
				}
				return extension;
			},
			// 修改排序
			sortUpdate(row){
				
				this.$http({
					url: this.$http.adornUrl('admin/question/updateChat'),
					method: 'post',
					data: this.$http.adornData({
						'chatId':row.chatId,
						'sort':row.sort
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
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
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
					
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.chat-record-page {
	overflow-x: hidden;
}

.chat-record-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.chat-record-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.chat-record-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.chat-record-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.chat-record-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.chat-record-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.chat-record-page__filter-input {
	width: 180px;
}

.chat-record-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.chat-record-page__table-card {
	margin-bottom: 0;
}

.chat-record-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.chat-record-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.chat-record-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.chat-record-page__cell-wrap {
	display: flex;
	align-items: flex-start;
	gap: 4px;
}

.chat-record-page__cell-clamp {
	display: -webkit-box;
	-webkit-box-orient: vertical;
	-webkit-line-clamp: 3;
	overflow: hidden;
	max-height: 80px;
}

.chat-record-page__popover-content {
	width: 200px;
	height: auto;
}

.chat-record-page__popover-content--wide {
	width: 400px;
	word-break: break-all;
	max-height: 500px;
	overflow: auto;
}

.chat-record-page__copy-btn {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
	margin: 5px;
	font-size: 18px;
	flex-shrink: 0;
}

.chat-record-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.chat-record-page >>> .el-table td,
.chat-record-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.chat-record-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.chat-record-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.chat-record-page >>> .el-input__inner:focus,
.chat-record-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.chat-record-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.chat-record-page__filter-item {
		width: 100%;
	}

	.chat-record-page__filter-input {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.chat-record-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
