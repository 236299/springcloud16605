const base = {
    get() {
        return {
            url : "http://localhost:8080/springcloud16605/",
            name: "springcloud16605",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springcloud16605/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于Spring Cloud的民宿管理平台"
        } 
    }
}
export default base
