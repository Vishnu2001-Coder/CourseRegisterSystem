let table=document.querySelector("table")
let body= document.querySelector("body")

window.addEventListener('load',()=>{
    
    fetch("http://localhost:8081/course") // end point
    .then((Response)=>Response.json())    //converting json
    .then((courses)=> {                   // all json objects set into table rows
          
        const datatable=document.getElementById("coursetable")

        courses.forEach(element => {
            
    var row= `
             <tr>
                <td>${element.id}</td>
                <td>${element.courseName}</td>
                <td>${element.name}</td>
                <td>${element.duration}</td>
            </tr>
            `;

            datatable.innerHTML+=row;
        });


        
        courses.forEach(element => {
  console.log(element); // check what keys actually exist
});

    })
})


