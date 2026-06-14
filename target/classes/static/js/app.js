// ===== 公共脚本 =====
function currentUser(){ try{return JSON.parse(localStorage.getItem("user"))}catch(e){return null} }
function logout(){ localStorage.removeItem("user"); location.href="login.html"; }
function requireRole(role){
  const u=currentUser();
  if(!u){ location.href="login.html"; return null; }
  if(role && u.role!==role){ alert("当前角色无权访问该页面"); location.href="login.html"; return null; }
  return u;
}
async function api(url,method="GET",body=null){
  const opt={method,headers:{"Content-Type":"application/json"}};
  if(body) opt.body=JSON.stringify(body);
  const res=await fetch(url,opt);
  const json=await res.json();
  if(json.code!==200){ alert(json.msg||"操作失败"); throw new Error(json.msg); }
  return json.data;
}
const STATUS={PENDING:{t:"待派单",c:"pending"},ASSIGNED:{t:"已派单",c:"assigned"},
              PROCESSING:{t:"处理中",c:"processing"},DONE:{t:"已完成",c:"done"}};
function statusBadge(s){const o=STATUS[s]||{t:s,c:""};return '<span class="badge badge--'+o.c+'">'+o.t+'</span>';}
function statusClass(s){return (STATUS[s]||{}).c||"";}
function roleText(r){return {USER:"报修用户",WORKER:"维修工",ADMIN:"管理员"}[r]||r;}
function tid(id){return "#"+String(id).padStart(4,"0");}
function esc(s){return (s==null?"":String(s)).replace(/[&<>"]/g,c=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;"}[c]));}
function fillUser(u){const el=document.getElementById("who");
  if(el&&u) el.innerHTML='<span class="rolepill">'+roleText(u.role)+'</span><span>'+esc(u.username)+'</span>';}
