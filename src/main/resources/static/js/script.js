function  iniciarSesion(){
    let usuario = document.getElementById("usuario").value;
    let password = document.getElementById("password").value;

    if(usuario === "" || password === ""){
        alert("Debe completar todos los cmpos");
        return;
    }
    if(usuario === "admin" && password === "123"){
        window.location.href="/principal"
    }else{
        alert("Usuario o contraseña incorrecta")
    }
}