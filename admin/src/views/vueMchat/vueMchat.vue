<template>
	<div class="vue-mchat-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">AI工具</span>
			<h1 class="vue-mchat-page__title">AI 智能问答</h1>
			<p class="vue-mchat-page__desc">与 DeepSeek 实时对话，支持文字与图片内容获取，输入问题后点击发送即可</p>
		</div>

		<div class="nf-filter-card">
			<div class="vue-mchat-page__filter-header">对话设置</div>
			<div class="vue-mchat-page__filter-body">
				<div class="vue-mchat-page__filter-item">
					<span class="vue-mchat-page__filter-label">获取内容类型</span>
					<el-radio-group v-model="messageType">
						<el-radio :label="1">文字</el-radio>
						<el-radio :label="2">图片</el-radio>
					</el-radio-group>
				</div>
			</div>
		</div>

		<div class="nf-table-card vue-mchat-page__chat-card">
			<div class="vue-mchat-page__chat-header">
				<div class="vue-mchat-page__chat-header-name">你好，DeepSeek为你服务</div>
			</div>

			<div
				class="vue-mchat-page__chat-body"
				id="ele"
				ref="dialogue_box"
				@scroll="scrollEvent($event)"
			>
				<div class="vue-mchat-page__msg vue-mchat-page__msg--user">
					<div class="vue-mchat-page__avatar">
						<img src="~@/assets/img/head.png" alt="" />
					</div>
					<div class="vue-mchat-page__msg-content">
						<div class="vue-mchat-page__bubble vue-mchat-page__bubble--user">
							{{ myPrompt }}
						</div>
					</div>
				</div>

				<div class="vue-mchat-page__msg vue-mchat-page__msg--ai">
					<div class="vue-mchat-page__avatar">
						<img src="~@/assets/img/avatar.png" alt="" />
					</div>
					<div class="vue-mchat-page__msg-content">
						<div class="vue-mchat-page__bubble vue-mchat-page__bubble--ai" v-if="messageTypeT==1">
							<div ref="infos">{{ myAnswer }}</div>
						</div>
						<div class="vue-mchat-page__bubble vue-mchat-page__bubble--ai" v-if="messageTypeT==2">
							<div v-if="myAnswer==''||myAnswer=='为您解答中,请耐心等待···'">
								为您解答中,请耐心等待···
							</div>
							<img v-else :src="myAnswer" class="vue-mchat-page__answer-img" alt="" />
						</div>
						<div class="vue-mchat-page__msg-actions" v-if="messageTypeT==1">
							<span class="vue-mchat-page__copy-btn" @click="copys(myAnswer)">
								<icon-svg name="bianji" class="el-icon-document-copy"></icon-svg>
							</span>
						</div>
					</div>
				</div>
			</div>

			<div class="vue-mchat-page__chat-footer">
				<el-input
					type="textarea"
					id="textarea"
					:rows="2"
					placeholder="请输入内容"
					v-model="content"
					@keyup.enter.native="sendTextarea(1)"
				></el-input>
				<el-button
					class="vue-mchat-page__send-btn"
					type="primary"
					size="small"
					:disabled="!content"
					@click="sendTextarea(1)"
				>发送</el-button>
			</div>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				myPrompt: '输入内容提问',
				myAnswer: '请在输入框输入要提问的内容',
				chatList: [],
				page: 1,
				size: 5,
				storeId: 0,
				targetId: "",
				userName: "",
				userId: "",
				chatId: "",
				type: "",
				current: 0,
				coverImg: "",
				sendType: "2",
				faceList: [],
				content: "",
				name: "",
				userHead: "",
				numlist: {},
				numlistL: [],
				info: {
					stockDate: this.getNowTime(),
				},
				emojiShow: false,
				dialogueInfo: {},
				dialogueList: [],
				loadText: "加载中...",
				pageNum: 1,
				loadText1: "加载中...",
				pageNum1: 1,
				startIndex: 1,
				center_wrapper_center_item: "center_wrapper_center_item",
				center_wrapper_center_item_reserve: "center_wrapper_center_item_reserve",
				homeData: [],
				models: '',
				typeId: '',
				tableDataLoading: false,
				deviceListIsFinish: false,
				deviceListIsLoad: false,
				deviceListnodata: false,
				deviceTip: "",
				pages: 0,
				messageType: 1,
				messageTypeT: 1,
			};
		},
		created() {
			this.loadEmojis();
		},
		watch: {
			$route: function(to, from) {
				if (to.name == "vueMchat") {
					let ele = document.getElementById("ele");
					this.$nextTick(() => {
						ele.scrollTop = ele.scrollHeight;
					});
				}
			},
		},
		activated() {
			this.initWebSocket();
		},
		methods: {
			initWebSocket() {
				const domain = window.location.hostname;
				this.websock = new WebSocket("wss://" + domain + "/wss/aiSocket/0");
				this.websock.onmessage = this.websocketonmessage;
				this.websock.onerror = this.websocketonerror;
				this.websock.onopen = this.websocketonopen;
				this.websock.onclose = this.websocketclose;
			},
			websocketonopen() {
				console.log("WebSocket连接成功");
			},
			websocketonerror() {
				console.log("WebSocket连接失败");
			},
			websocketonmessage(e) {
				let msg = JSON.parse(e.data);
				if (msg.code == 200) {
					if (msg.content) {
						if (msg.messageType == 1) {
							this.messageTypeT = 1
							if (this.myAnswer == '为您解答中,请耐心等待···') {
								this.myAnswer = ''
							}
							this.myAnswer = this.myAnswer + msg.content
						}
						if (msg.messageType == 2) {
							this.messageTypeT = 2
							if (this.myAnswer == '为您解答中,请耐心等待···') {
								this.myAnswer = ''
							}
							this.myAnswer = msg.content
						}
					}
				} else {
					this.$message({
						message: msg.content,
						type: 'warning',
						duration: 1500,
						onClose: () => {
							initWebSocket()
						}
					})
				}
			},
			websocketclose(e) {
				console.log("已关闭连接", e);
			},
			loadEmojis() {
				const appData = require("@/assets/img/emojis.json");
				for (let i in appData) {
					this.faceList.push(appData[i].char);
				}
			},
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear();
				var month = now.getMonth();
				var date = now.getDate();
				var hour = now.getHours();
				var minute = now.getMinutes();
				var second = now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date} ${hour}:${minute}:${second}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			getEmo(index) {
				var textArea = document.getElementById("textarea");

				function changeSelectedText(obj, str) {
					if (window.getSelection) {
						textArea.setRangeText(str);
						textArea.selectionStart += str.length;
						textArea.focus();
					} else if (document.selection) {
						obj.focus();
						var sel = document.selection.createRange();
						sel.text = str;
					}
				}
				changeSelectedText(textArea, this.faceList[index]);
				this.description = textArea.value;
				this.emojiShow = false;
				return;
			},
			clickItem2() {
				this.$http({
					url: this.$http.adornUrl("admin/question/getChatList"),
					method: "get",
					params: this.$http.adornParams({
						userId: 0,
						page: this.page,
						limit: 1000
					}),
				}).then(({
					data
				}) => {
					let returnData = data.data;
					var arrs = returnData.records.reverse();
					if (this.page == 1) {
						this.dialogueList = arrs;
					} else {
						this.dialogueList = [...arrs, ...this.dialogueList]
					}
					this.pages = returnData.pages
					let ele = document.getElementById("ele");
					this.$nextTick(() => {
						ele.scrollTop = ele.scrollHeight;
					});
				});
			},
			sendTextarea(type) {
				this.myPrompt = this.content
				this.myAnswer = '为您解答中,请耐心等待···'
				let data = {
					content: this.content,
					messageType: this.messageType,
					userMessageType: 1,
				};
				this.numlist = data;
				data = JSON.stringify(data);
				this.websock.send(data);
				this.content = "";
				this.dialogueList.push(this.numlist);
				let elea = document.getElementById("ele");
				this.$nextTick(() => {
					elea.scrollTop = elea.scrollHeight;
				});
				return
				this.tableDataLoading = true;
				this.$http({
					url: this.$http.adornUrl("admin/question/put"),
					method: "post",
					params: this.$http.adornParams({
						prompt: this.content,
						model: this.models,
					}),
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.myAnswer = data.data
						this.content = ''
					} else {
						datas.answer = data.msg
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.clickItem2()
							}
						})
					}
				});
				this.numlist = datas;
				this.content = "";
				this.dialogueList.push(this.numlist);
				let ele = document.getElementById("ele");
				this.$nextTick(() => {
					ele.scrollTop = ele.scrollHeight;
				});
			},
			handleAvatarSuccess(file, fileList) {
				this.coverImg = file.data;
				this.content = this.coverImg;
				this.sendTextarea(2);
			},
			animeDat() {
				for (var i in this.homeData) {
					if (this.typeId == this.homeData[i].typeId) {
						this.models = this.homeData[i].apiModId
					}
				}
				this.clickItem2()
			},
			onClicks() {
				this.$http({
					url: this.$http.adornUrl('admin/questionType/getTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 100
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						let returnData = data.data.records;
						this.homeData = returnData;
						this.models = returnData[0].apiModId
						this.typeId = returnData[0].typeId
					}
				})
			},
			scrollEvent(e) {
				if (e instanceof Event) {
					let el = e.target;
					let scrollTop = el.scrollTop;
					if (scrollTop == 0) {
						console.log("到顶了");
						setTimeout(() => {
							if (this.page < this.pages) {
								this.page = this.page + 1
								this.clickItem2();
							}
						}, 500);
					}
				}
			},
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
		},
		mounted() {
		},
	};
</script>

<style scoped>
.vue-mchat-page {
	overflow-x: hidden;
}

.vue-mchat-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.vue-mchat-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.vue-mchat-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.vue-mchat-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.vue-mchat-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.vue-mchat-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.vue-mchat-page__chat-card {
	margin-bottom: 0;
	padding: 0;
	display: flex;
	flex-direction: column;
	min-height: 520px;
	overflow: hidden;
}

.vue-mchat-page__chat-header {
	padding: 16px 20px;
	border-bottom: 1px solid var(--nf-border, #e8eaed);
	flex-shrink: 0;
}

.vue-mchat-page__chat-header-name {
	font-size: 16px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.vue-mchat-page__chat-body {
	flex: 1;
	overflow-y: auto;
	padding: 16px 20px;
	background: var(--nf-page-bg, #f4f6fa);
	min-height: 360px;
	max-height: calc(100vh - 420px);
}

.vue-mchat-page__msg {
	display: flex;
	margin-bottom: 20px;
	position: relative;
}

.vue-mchat-page__msg--user {
	flex-direction: row-reverse;
}

.vue-mchat-page__avatar {
	flex-shrink: 0;
}

.vue-mchat-page__avatar > img {
	width: 40px;
	height: 40px;
	border-radius: 50%;
	object-fit: cover;
}

.vue-mchat-page__msg-content {
	margin: 0 12px;
	max-width: 70%;
	display: flex;
	flex-direction: column;
}

.vue-mchat-page__msg--user .vue-mchat-page__msg-content {
	align-items: flex-end;
}

.vue-mchat-page__bubble {
	max-width: 100%;
	font-size: 14px;
	line-height: 22px;
	padding: 12px 16px;
	border-radius: 8px;
	word-wrap: break-word;
	word-break: break-all;
	position: relative;
}

.vue-mchat-page__bubble--user {
	background: var(--nf-brand-lite, #ffe7e6);
	color: var(--nf-text-regular, #303133);
	border: 1px solid rgba(255, 53, 48, 0.15);
}

.vue-mchat-page__bubble--ai {
	background: #fff;
	color: var(--nf-text-regular, #303133);
	border: 1px solid var(--nf-border, #e8eaed);
	box-shadow: 0 1px 2px rgba(0, 0, 0, 0.04);
}

.vue-mchat-page__answer-img {
	width: 200px;
	height: auto;
	border-radius: 6px;
	display: block;
}

.vue-mchat-page__msg-actions {
	margin-top: 8px;
}

.vue-mchat-page__copy-btn {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
	font-size: 18px;
	display: inline-flex;
	align-items: center;
}

.vue-mchat-page__copy-btn:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.vue-mchat-page__chat-footer {
	flex-shrink: 0;
	padding: 12px 16px 16px;
	border-top: 1px solid var(--nf-border, #e8eaed);
	background: #fff;
	position: relative;
}

.vue-mchat-page__send-btn {
	position: absolute;
	bottom: 20px;
	right: 20px;
	width: 88px;
	background-color: transparent !important;
	border-color: var(--nf-brand, #ff3530) !important;
	color: var(--nf-brand, #ff3530) !important;
}

.vue-mchat-page__send-btn:hover:not(:disabled),
.vue-mchat-page__send-btn:focus:not(:disabled) {
	background-color: var(--nf-brand-lite, #ffe7e6) !important;
	border-color: var(--nf-brand, #ff3530) !important;
	color: var(--nf-brand-deep, #fc0600) !important;
}

.vue-mchat-page__send-btn:disabled {
	background-color: transparent !important;
	border-color: var(--nf-border, #e8eaed) !important;
	color: var(--nf-text-sub, #909399) !important;
}

.vue-mchat-page >>> .el-textarea__inner {
	min-height: 72px;
	resize: none;
	border: 1px solid var(--nf-border, #e8eaed);
	border-radius: 6px;
	background: #fff;
	padding: 8px 100px 8px 12px;
	font-size: 14px;
	line-height: 1.5;
}

.vue-mchat-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

.vue-mchat-page >>> .el-radio__input.is-checked .el-radio__inner {
	border-color: var(--nf-brand, #ff3530);
	background: var(--nf-brand, #ff3530);
}

.vue-mchat-page >>> .el-radio__input.is-checked + .el-radio__label {
	color: var(--nf-brand, #ff3530);
}

.vue-mchat-page >>> .el-radio__inner:hover {
	border-color: var(--nf-brand, #ff3530);
}
</style>

<style lang="scss">
.el-popover {
	height: 200px;
	width: 400px;
	overflow: scroll;
	overflow-x: auto;
	font-size: 20px;
}
</style>
