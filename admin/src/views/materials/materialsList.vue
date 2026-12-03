<template>
	<div class="materials-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">内容管理</span>
			<h1 class="materials-list-page__title">内容列表</h1>
			<p class="materials-list-page__desc">按分类管理文章、图片与分类内容，支持名称筛选、启用状态切换与二级文章维护</p>
		</div>

		<div class="nf-filter-card">
			<div class="materials-list-page__filter-header">筛选条件</div>
			<div class="materials-list-page__filter-body">
				<div class="materials-list-page__filter-item">
					<span class="materials-list-page__filter-label">名称</span>
					<el-input
						class="materials-list-page__filter-input"
						@keydown.enter.native="selectW"
						clearable
						v-model="helpWordTitleT"
						placeholder="请输入名称"
					></el-input>
				</div>
				<div class="materials-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="selectW">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleansW">重置</el-button>
					<el-button
						size="small"
						type="primary"
						icon="el-icon-plus"
						:disabled="!isAuth('materialsList:add')"
						@click="addNoticewz(1)"
					>添加</el-button>
				</div>
			</div>
		</div>

		<div class="materials-list-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane v-for="(item,index) in classifyIds" :key="index" :label="item.name" :name="'index'+index">
					<div class="nf-table-card materials-list-page__table-card">
						<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
				<el-table-column prop="wordId" label="编号" width="80" fixed="left">
				</el-table-column>
				<el-table-column prop="classify" label="内容类型" width="140" fixed="left">
					<template slot-scope="scope">
						<span v-if="scope.row.classify == 1">文章</span>
						<span v-if="scope.row.classify == 2">分类</span>
						<span v-if="scope.row.classify == 3">图片</span>
						<span v-if="scope.row.classify == 4">分类图</span>
						<span v-if="scope.row.classify == 5">文字图</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="标题" fixed="left">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover" v-if="scope.row.title">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.title}}</div>
							<div style="width: 300px;">{{scope.row.title}}</div>
						</el-popover>
						<div v-else> - </div>
					</template>
				</el-table-column>
				<el-table-column prop="titleImg" label="图片" width="200">
					<template slot-scope="scope">
						<div v-if="scope.row.titleImg">
							<div v-for="(item,index) in scope.row.titleImg.split(',')" :key="index"
								style="display: inline-block; margin: 3px;">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
									<img style="width: 300px; height: auto" :src="item" alt="">
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="content" label="内容" width="300">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover" v-if="scope.row.content">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.content}}</div>
							<div style="width: 300px;">{{scope.row.content}}</div>
						</el-popover>
						<div v-else> - </div>
					</template>
				</el-table-column>
				
				<el-table-column prop="pageViews" label="浏览量" width="80">
				</el-table-column>
				<el-table-column prop="sort" label="排序" width="80">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column prop="status" label="是否启用" width="100" fixed="right">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.status" @change="change(scope.row)"
							:disabled="!isAuth('materialsList:update')" :active-value="1"
							:inactive-value="2" active-color="#13ce66" inactive-color="#ff4949">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="160" fixed="right">
					<template slot-scope="scope">
						<el-button style='margin:5px;' size="mini" v-if="scope.row.classify==2" type="primary"
							icon="document" @click="NoticewzBtm(scope.row)">文章内容</el-button>
						<el-button style='margin:5px;' size="mini" type="primary"
							:disabled="!isAuth('materialsList:update')" @click="updateswz(scope.row)">编辑
						</el-button>
						<el-button style='margin:5px;' size="mini" type="danger"
							:disabled="!isAuth('materialsList:delete')" @click="deleteswz(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
						</el-table>
						<div class="materials-list-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
								layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>
			</el-tabs>
		</div>

		<!-- 添加弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible2" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">内容分类：</span>
				<el-select v-model="classifyIdFl" placeholder="请选择类型" style="width: 80%;">
					<el-option v-for="(item,index) in classifyFlList" :key="item.index" :label="item.label"
						:value="item.value">
					</el-option>
				</el-select>
			</div>
			<div >
				<div style="margin-bottom: 10px;">
					<span style="width: 100px;display: inline-block;text-align: right;">标题：</span>
					<el-input style="width: 80%;" v-model="title" placeholder="请输入标题"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="classifyIdFl==1">
					<span style="width: 100px;display: inline-block;text-align: right;">作者：</span>
					<el-input style="width: 80%;" v-model="author" placeholder="请输入文章作者"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="classifyIdFl==1">
					<span style="width: 100px;display: inline-block;text-align: right;">来源：</span>
					<el-input style="width: 80%;" v-model="platform" placeholder="请输入来源"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="classifyIdFl!=2">
					<span style="width: 100px;display: inline-block;text-align: right;">浏览量：</span>
					<el-input style="width: 80%;" v-model="pageViews" placeholder="请输入浏览量"></el-input>
				</div>
				
				<div style="margin-bottom: 10px;">
					<span style="width: 100px;display: inline-block;text-align: right;">排序：</span>
					<el-input-number style="width: 80%;" size="medium" v-model="sort"></el-input-number>
				</div>
				<div style="margin-bottom: 10px;display: flex;align-items: center;" v-if="classifyIdFl==3">
					<span style="width: 100px;display: inline-block;text-align: right;">图片：</span>
					<div style="display: flex;flex-wrap: wrap;">
						<div class="imgs" v-for="(item,index) in titleImg" :key="index">
							<img width="100%" class="images" height="100%" :src="item" alt="">
							<span class="dels">
								<i class="el-icon-delete" @click="dels(index)"></i>
							</span>
						</div>
						<div class="imgs">
							<el-upload :action="$http.adornUrlUp('alioss/upload')"
								style="border: 1px dashed #c0ccda;text-align: center;line-height: 148px; "
								:show-file-list="false" :on-success="handleRemove" v-if="titleImg.length<1">
								<i class="el-icon-plus"></i>
							</el-upload>
						</div>
					</div>
				</div>
				<div style="margin-bottom: 10px;" v-if="classifyIdFl!=3">
					<span style="width: 100px;display: inline-block;text-align: right;">文章内容：</span>
					<quill-editor ref="myTextEditor" v-model="content" :options="quillOption"
						style="padding-bottom: 50px;height: 500px;width: 80%;display: inline-table;margin-bottom: 60px;">
					</quill-editor>
				</div>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="releasNoticeTowz()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 添加二级内容弹框 -->
		<el-dialog title="添加二级内容" :visible.sync="dialogFormVisibleBi" center width="60%">
			<div style="margin-bottom: 10px;">
				<span style="width: 50px;display: inline-block;text-align: right;">标题：</span>
				<el-input style="width: 80%;" v-model="title2" placeholder="请输入标题"></el-input>
			</div>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 50px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="img2" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="img2" :src="img2" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="text-align: center;">
				<el-button @click="dialogFormVisibleBi = false">取 消</el-button>
				<el-button type="primary" @click="datasBtn1()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 添加三级内容弹框 -->
		<el-dialog title="添加三级内容" :visible.sync="dialogFormVisibleS" center width="60%">
			<div style="margin-bottom: 10px;">
				<span style="width: 50px;display: inline-block;text-align: right;">标题：</span>
				<el-input style="width: 80%;" v-model="title2" placeholder="请输入标题"></el-input>
			</div>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 50px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="img2" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="img2" :src="img2" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="text-align: center;">
				<el-button @click="dialogFormVisibleS = false">取 消</el-button>
				<el-button type="primary" @click="datasBtn()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 二级文章列表 -->
		<el-dialog title="二级文章列表" :visible.sync="dialogFormVisible4" center width="80%">
			<div style="margin: 10px; display: inline-block;">
				<span>标题：</span>
				<el-input style="width:150px;" @keydown.enter.native="selectW" v-model="helpWordTitle2"
					placeholder="请输入标题"></el-input>
			</div>
			<div style="margin:10px;display: inline-block;">
				<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="selectW2">查询
				</el-button>
				<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="cleansW2">重置
				</el-button>
				<el-button style='margin-left:15px;' size="mini" :disabled="!isAuth('materialsList:add')" type="primary"
					icon="document" @click="addNoticewz(2)">添加</el-button>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<el-table v-loading="tableDataLoading2" :data="tableData2.list">
				<el-table-column prop="wordId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="classify" label="内容类型" width="140">
					<template slot-scope="scope">
						<span v-if="scope.row.classify == 1">文章</span>
						<span v-if="scope.row.classify == 2">分类</span>
						<span v-if="scope.row.classify == 3">图片</span>
						<span v-if="scope.row.classify == 4">分类图</span>
						<span v-if="scope.row.classify == 5">文字图</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="标题">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover" v-if="scope.row.title">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.title}}</div>
							<div style="width: 300px;">{{scope.row.title}}</div>
						</el-popover>
						<div v-else> - </div>
					</template>
				</el-table-column>
				<el-table-column prop="content" label="内容">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover" v-if="scope.row.content">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.content}}</div>
							<div style="width: 500px;" v-html="scope.row.content"></div>
						</el-popover>
						<div v-else> - </div>
					</template>
				</el-table-column>
				<el-table-column prop="author" label="作者" width="100">
				</el-table-column>
				<el-table-column prop="platform" label="来源" width="100">
				</el-table-column>
				<el-table-column prop="pageViews" label="浏览量" width="100">
				</el-table-column>
				<el-table-column prop="sort" label="排序" width="80">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column prop="status" label="是否启用" width="100" fixed="right">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.status" @change="change(scope.row)"
							:disabled="!isAuth('materialsList:update')" :active-value="1"
							:inactive-value="2" active-color="#13ce66" inactive-color="#ff4949">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="160"  fixed="right">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('materialsList:update')"
							@click="updateswz(scope.row)">编辑
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('materialsList:delete')"
							@click="deleteswz(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit2" :current-page="page2"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData2.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 二三级内容 弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisibleNr" center width="80%">
			<div v-for="(item,index) in twoContent" :key="index"
				style="display: inline-block;margin: 10px;padding: 5px;border: 1px solid #efefef;border-radius: 5px;width: 200px;height: 200px;padding: 10px;">
				<img :src="item.img" style="width: 100%;height: 80%;" />
				<div
					style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;max-height:80px;">
					{{item.title}}
				</div>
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
	export default {
		name: 'news',
		components: {
			quillEditor
		},
		data() {
			return {
				limit: 10,
				page: 1,
				state: 1,

				sort: 0,
				titleImg: [], //主图
				title: '',
				content: '',
				twoTitle: '',
				threeTitle: '',
				twoContent: [],
				threeContent: [],
				wordId: '',
				bannerId: '',
				parentId: 0,
				classify: '',
				status: '',
				author:'',
				platform:'',
				pageViews:'',

				remark: '',
				createTime: '',
				helpClassifyName: '',
				helpClassifyId: '',
				classifyId: '',
				classifyIdT: '',
				classifyIds: [],
				classifyFlList: [{
						value: 1,
						label: '文章'
					},
					{
						value: 2,
						label: '分类'
					},
					{
						value: 3,
						label: '图片'
					},
					{
						value: 4,
						label: '分类图'
					},
					{
						value: 5,
						label: '文字图'
					},
				],
				form: {
					helpClassifyId: '',
					state: '',
					sort: '',
					helpClassifyName: '',
					createTime: '',
					remark: ''
				},

				classifyIdFl: '',
				formwz: {
					helpWordId: '',
					picture: '',
					articleUrl: '',
					content: '',
					title: '',
					twoTitle: '',
					threeTitle: '',
					twoContent: [],
					threeContent: [],


					helpClassifyId: '',
					createTime: '',
					sort: 0,
				},
				info: {
					stockDate: this.getNowTime(), //日期
				},
				picture: '',
				picture2: '',
				articleUrl: '',

				title: '',
				formLabelWidth: '200px',
				activeName: 'index0',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				tableData: {},
				tableDataF: {},
				parentIdnum: '',
				helpClassifyNameT: '',
				classnum: [{
						value: '0',
						label: '一级分类'
					},
					{
						value: '1',
						label: '二级分类'
					}
				],
				value: [],
				quillOption: quillConfig,
				helpWordTitleT: '',
				dialogFormVisible4: false,
				limit2: 10,
				page2: 1,
				helpWordTitle2: '',
				tableData2: {},
				dialogVisible: false,
				tableDataLoading2: false,
				parentId: '',
				datas: {},
				title2: '',
				img2: '',
				dialogFormVisibleBi: false,
				dialogFormVisibleS: false,
				indexType: '',
				itemIndex: '',
				titles: '',
				dialogFormVisibleNr: false,
			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			handleClick(tab, event) {
				this.page = 1
				 for(var i in this.classifyIds){
					 if(tab._props.label == this.classifyIds[i].name){
						 this.classifyIdT = this.classifyIds[i].id
						 this.articleSelect()
					 }
				 }
				 
				// if (tab._props.label == '内容列表') {
				// 	// this.dataSelectW()
				// 	this.articleSelect()
				// }
			},
			handleSizeChange(val) {
				this.limit = val;
				this.articleSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.articleSelect()
			},
			handleAvatarSuccess(file) {
				this.img2 = file.data;
			},
			handleAvatarSuccess2(file2) {
				this.formwz.picture = file2.data;
			},


			// 添加文章弹框
			addNoticewz(index) {
				this.titles = '添加'
				if(index==1){
					this.parentId = 0
				}
				this.wordId = ''
				this.bannerId = this.classifyIdT
				
				this.title = ''
				this.classifyIdFl = ''
				this.content = ''
				this.twoTitle = ''
				this.threeTitle = ''
				this.twoContent = []
				this.threeContent = []
				this.sort = 0
				this.status = 1
				this.titleImg = []
				this.author = ''
				this.platform = ''
				this.pageViews = ''
				
				




				this.dialogFormVisible2 = true
			},
			// 添加文章
			releasNoticeTowz() {
				if (this.classifyIdFl == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择分类',
						type: 'warning'
					});
					return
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

				// if (this.content == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入内容',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				if (this.titles == '添加') {
					var url = 'word/insertWord'
				} else {
					var url = 'word/updateWord'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'wordId': this.wordId,
						'content': this.content,
						'bannerId': this.bannerId,
						'parentId': this.parentId,
						'classify': this.classifyIdFl,
						'sort': this.sort,
						'title': this.title,
						'twoTitle': this.twoTitle,
						'threeTitle': this.threeTitle,
						'twoContent': JSON.stringify(this.twoContent),
						'threeContent': JSON.stringify(this.threeContent),
						'status': this.status,
						'titleImg': this.titleImg.toString(),
						'author': this.author,
						'platform': this.platform,
						'pageViews':this.pageViews,



					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible2 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								if(this.parentId==0){
									this.articleSelect()
								}else{
									this.articleSelect2()
								}
								
								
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
			// 编辑文章弹框
			updateswz(rows) {
				this.titles = '修改'
				
				this.wordId = rows.wordId;
				this.bannerId = rows.bannerId
				this.sort = rows.sort;
				this.content = rows.content;
				this.title = rows.title;
				this.classifyIdFl = rows.classify;
				this.twoTitle = rows.twoTitle;
				this.threeTitle = rows.threeTitle
				this.status = rows.status
				if (rows.twoContent) {
					this.twoContent = rows.twoContent.split(',')
				} else {
					this.twoContent = []
				}
				if (rows.threeContent) {
					this.threeContent = rows.threeContent.split(',')
				} else {
					this.threeContent = []
				}
				if (rows.titleImg) {
					this.titleImg = rows.titleImg.split(',')
				} else {
					this.titleImg = []
				}
				this.author = rows.author
				this.platform = rows.platform
				this.pageViews = rows.pageViews
				
				this.dialogFormVisible2 = true;



			},
			// 修改文章
			amendNoticeTowz() {
				this.$http({
					url: this.$http.adornUrl('help/updateHelpWord'),
					method: 'post',
					data: this.$http.adornData({
						'helpWordId': this.formwz.helpWordId,
						'content': this.formwz.content,
						'helpClassifyId': this.formwz.helpClassifyId,
						'title': this.formwz.title,
						'createTime': this.info.stockDate,
						'sort': this.formwz.sort,
						'twoTitle': this.formwz.twoTitle,
						'threeTitle': this.formwz.threeTitle,
						'twoContent': this.formwz.twoContent.toString(),
						'threeContent': this.formwz.threeContent.toString(),


					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible3 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.articleSelect()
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
			// 删除文章
			deleteswz(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('word/deleteWord'),
						method: 'post',
						params: this.$http.adornParams({
							'wordId': row.wordId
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
									if(row.parentId==0){
										this.articleSelect()
									}else{
										this.articleSelect2()
									}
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

			// 分类无分页
			dataSelectW() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('banner/selectBannerPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 50,
						'state': '',
						'classify': 1,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					this.classifyIds = []
					let returnData = data.data.list;
					var arr = []
					for(var i in returnData){
						if(returnData[i].id!=1){
							arr.push(returnData[i])
						}
					}
					this.classifyIdT = arr[0].id
					this.classifyIds = arr
					this.articleSelect()
				})
			},
			// 获取文章管理数据
			articleSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('word/selectWordList'),
					method: 'get',
					params: this.$http.adornParams({
						'bannerId': this.classifyIdT,
						'title': this.helpWordTitleT,
						'content': '',
						'page': this.page,
						'limit': this.limit,
						'parentId': 0

					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			handleChange(value) {
				this.value.forEach(element => {
					this.parentId = element
				})
			},

			// 查询
			selectW() {
				for (var i in this.classifyIds) {
					if (this.classifyIds[i].id == this.classifyIdT) {
						this.classify = this.classifyIds[i].classify
					}
				}


				this.page = 1
				this.articleSelect()
			},
			// 重置
			cleansW() {
				this.helpWordTitleT = ''
				this.page = 1
				this.articleSelect()
				this.dataSelectW()
			},
			// 二级文章内容
			NoticewzBtm(row) {
				console.log(row.wordId)

				this.parentId = row.wordId
				this.articleSelect2()
				this.dialogFormVisible4 = true
			},
			// 获取文章管理数据
			articleSelect2() {
				this.tableDataLoading2 = true
				this.$http({
					url: this.$http.adornUrl('word/selectWordList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId': this.parentId,
						'bannerId': '',
						'title': this.helpWordTitle2,
						'content': '',
						'page': this.page2,
						'limit': this.limit2,


					})
				}).then(({
					data
				}) => {
					this.tableDataLoading2 = false
					let returnData = data.data;
					this.tableData2 = returnData
				})
			},
			// 查询
			selectW2() {
				this.page2 = 1
				this.articleSelect2()
			},
			// 重置
			cleansW2() {
				this.helpWordTitle2 = ''
				this.page2 = 1
				this.articleSelect2()
			},
			handleSizeChange2(val) {
				this.limit2 = val;
				this.articleSelect2()
			},
			handleCurrentChange2(val) {
				this.page2 = val;
				this.articleSelect2()
			},
			// 详情图片上传
			handleRemove(file, ) {
				this.titleImg.push(file.data);
			},
			// 删除详情图
			dels(index) {
				console.log(this.activityImg)
				this.titleImg.splice(index, 1);

			},
			// 打开 二 三级内容
			guigeBtn1(ind, index, item) {

				this.indexType = ind
				this.itemIndex = index
				if (ind == 1) {
					this.title2 = ''
					this.img2 = ''
				} else {
					this.title2 = this.twoContent[index].title
					this.img2 = this.twoContent[index].img
					// this.datas = this.twoContent[index]

				}

				this.dialogFormVisibleBi = true
				console.log('this.twoContent-----2', this.twoContent)
			},
			// 添加
			datasBtn1() {
				if (this.title2 == '' || this.img2 == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '标题/图片不能为空',
						type: 'warning'
					});
					return
				} else {
					var dataA = {
						title: this.title2,
						img: this.img2
					}
					if (this.indexType == 1) {

						this.twoContent.push(dataA);
					} else {
						this.twoContent[this.itemIndex] = dataA
					}
					console.log('this.twoContent---3', this.twoContent)
					this.dialogFormVisibleBi = false
				}

			},
			// 删除 二 三级内容
			deleteBtn1(index) {
				this.twoContent.splice(index, 1);

			},
			// 打开 二 三级内容
			guigeBtn(ind, index, item) {
				this.indexType = ind
				this.itemIndex = index
				if (ind == 1) {
					this.title2 = ''
					this.img2 = ''
				} else {
					this.title2 = this.threeTitle[index].title
					this.img2 = this.threeTitle[index].img
					// this.datas = this.twoContent[index]

				}
				this.dialogFormVisibleS = true
			},
			// 添加
			datasBtn() {
				if (this.title2 == '' || this.img2 == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '标题/图片不能为空',
						type: 'warning'
					});
					return
				} else {
					var dataA = {
						title: this.title2,
						img: this.img2
					}
					if (this.indexType == 1) {

						this.threeContent.push(dataA);
					} else {
						this.threeContent[this.itemIndex] = dataA
					}
					console.log('this.threeContent', this.threeContent)
					this.dialogFormVisibleS = false
				}

			},
			// 删除 二 三级内容
			deleteBtn(index) {
				this.threeContent.splice(index, 1);

			},
			// 查看二级内容
			erjiBtn(row, index) {
				if (index == 1) {
					this.titles = '二级内容'
				} else {
					this.titles = '三级内容'
				}

				this.twoContent = JSON.parse(row)
				this.dialogFormVisibleNr = true
			},
			// 是否启用
			change(row) {
				this.$http({
					url: this.$http.adornUrl('word/updateWord'),
					method: 'post',
					data: this.$http.adornData(row)
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.articleSelect()
							}
						})
					}else{
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.articleSelect()
							}
						})
					}
					
				})
			},
		},
		mounted() {
			this.dataSelectW()

		}
	};
</script>

<style scoped>
.materials-list-page {
	overflow-x: hidden;
}

.materials-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.materials-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.materials-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.materials-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.materials-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.materials-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.materials-list-page__filter-input {
	width: 200px;
}

.materials-list-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.materials-list-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.materials-list-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.materials-list-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.materials-list-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.materials-list-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.materials-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.materials-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.materials-list-page >>> .el-table td,
.materials-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.materials-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.materials-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.materials-list-page >>> .el-input__inner:focus,
.materials-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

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

@media (max-width: 768px) {
	.materials-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.materials-list-page__filter-item {
		width: 100%;
	}

	.materials-list-page__filter-input {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.materials-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>