let pedido = []

function adicionar(item){

pedido.push(item)

alert(item + " adicionado ao pedido")

}

function enviarPedido(){

let numero = "5541999999999"

let mensagem = "Olá, gostaria de pedir:%0A"

pedido.forEach(item => {

mensagem += "- " + item + "%0A"

})

window.open("https://wa.me/" + numero + "?text=" + mensagem)

}

function buscar(texto){

texto = texto.toLowerCase()

let itens = document.querySelectorAll(".card, li")

itens.forEach(item => {

let nome = item.innerText.toLowerCase()

if(nome.includes(texto)){
s
item.style.display="block"

}else{

item.style.display="none"

}

})

}