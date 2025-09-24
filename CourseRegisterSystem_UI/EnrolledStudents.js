window.addEventListener('load',()=>
 fetch("http://localhost:8081/registerCourse")
.then((Response)=>Response.json())
.then((Enrolls)=>{

    Enrolls.forEach(element => {
        console.log(element)   
    });

    const enrolledTable=document.getElementById("enrolledTable")

    Enrolls.forEach(element=>{
      var row=`  <tr>
            <td>${element.id}</td>
            <td>${element.name}</td>
            <td>${element.course}</td>
            <td>${element.emailId}</td>  
        </tr>`

        enrolledTable.innerHTML+=row
    })
})



)