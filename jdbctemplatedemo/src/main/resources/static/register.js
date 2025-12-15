$(document).ready(function(){
$("#registerForm").validate({
 rules:{
 fullName:{
 required:true,
 minlength:3
 }
 },
 messages:{
fullName:{
 required:"please enter full name",
 minlength:"please enter atleast 3 characters"
 }
},
errorPlacement: function(error,element){
element.next().next().append(error);
}
})
})