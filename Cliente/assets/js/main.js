//Endereço da API
const uri = "http://localhost:4567/api-bank";
// Lista de funcionarios, let não é uma boa prática de variável global, mas é uma exceção nesse caso
let funcionarios = []
let frm = document.getElementById("frmFuncionario")
var cargos = document.getElementById("cargo").options

//Toda vez que você clica em 'submit'
frm.onsubmit = (evento) => {
    // Alterar 
    if (validate(evento)) {
        var formData = readFormData();
        if (formData.id == null ||
            formData.id == undefined)
            mantemRegistro(formData);
        else
            mantemRegistro(formData);
        resetForm();
    }

}

function validate(evento){
    evento.preventDefault()
    evento.stopPropagation()
    return true
}

// Roda quando você clica no botão para enviar o registro.
function mantemRegistro(formData){
    fetch(`${uri}/persistir-funcionario`, {
        method: "POST",
        mode: 'cors',
        cache: 'no-cache',
        headers: {
            "Accept": "application/json",
            "Content-Type": "application/json"
        },
        body: JSON.stringify(formData)
    })
    .catch((error) => {
        console.error("Falha ao conectar", error)
    })
    .then( () => {
        getFuncionarios()
        resetForm()
    })
}

window.onload = (evento) => {
    this._displayFuncionarios(this.getFuncionarios())
}

function getFuncionarios()
{
    fetch(`${uri}/recuperar-funcionarios`)
    .then(response => response.json())
    .then(data => _displayFuncionarios(data))
    .catch(error => console.error("Não foi possível recuperar os funcionários!", error))
}

function _displayFuncionarios(data){
    funcionarios = data
    const tBody = document.getElementById("funcionariosTable")
    tBody.innerHTML = ""
    
    data.forEach(item => {
        let btnEditar = document.createElement("a")    
        btnEditar.className = "edit"
        btnEditar.innerHTML = "Editar"
        btnEditar.setAttribute("onclick", `editarFuncionario(${item.id})`)

        let btnExcluir = document.createElement("a")
        btnExcluir.className = "delete"
        btnExcluir.innerHTML = "Excluir"
        btnExcluir.setAttribute("onclick", `deletarFuncionario(${item.id})`)

        let tr = tBody.insertRow();

        let td1 = tr.insertCell(0)
        let nome = document.createTextNode(item.nome);
        td1.appendChild(nome);

        let td2 = tr.insertCell(1);
        let idade = document.createTextNode(item.idade);
        td2.appendChild(idade);

        let td3 = tr.insertCell(2);
        let documento = document.createTextNode(item.documento);
        td3.appendChild(documento);

        let td4 = tr.insertCell(3);
        let cargo = document.createTextNode(cargos[item.cargo.id - 1].innerHTML);
        td4.appendChild(cargo);

        let td5 = tr.insertCell(4)
        td5.appendChild(btnEditar)
        td5.appendChild(btnExcluir)

    })

    funcionarios = data
}

function deletarFuncionario(id){

    var funcionario = funcionarios.find(item => item.id === id)

    if(!confirm('Deseja remover o funcionario?')){
        return
    }

    fetch(`${uri}/remover-funcionario`,{
        method: 'DELETE',
        headers: {
            "Accept": "application/json",
            "Content-Type": "application/json"
        },
        body: JSON.stringify(funcionario)
    })
    .then(() => getFuncionarios())
}

function editarFuncionario(id) {
    const item = funcionarios.find( item => item.id === id)
    document.getElementById("id").value = item.id;
    document.getElementById("nome").value = item.nome;
    document.getElementById("idade").value = item.idade;
    document.getElementById("documento").value = item.documento;
    document.getElementById("cargo").value = item.cargo.id;
}

function readFormData() {
    var formData = {};
    if(document.getElementById("id").value !== '' &&
        document.getElementById("id").value != null && 
    document.getElementById("id").value != undefined){
        formData["id"] = document.getElementById("id").value ;
    }
    formData["nome"] = document.getElementById("nome").value;
    formData["idade"] = document.getElementById("idade").value;
    formData["documento"] = document.getElementById("documento").value;
    formData["cargo"] = {
        id: document.getElementById("cargo").value,
        nome: cargos[document.getElementById("cargo").selectedIndex].innerHTML
    };
    return formData;
}

function resetForm() {
    document.getElementById("id").value = "";
    document.getElementById("nome").value = "";
    document.getElementById("idade").value = "";
    document.getElementById("documento").value = "";
    document.getElementById("cargo").value = "";
}
