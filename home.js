let names = "Arun";
let age = 20;
let city = "Madurai";

console.log(names, age, city);


let a = 10;
let b = 5;

let sum = a + b;

console.log("Sum =", sum);


var a = 10;
let b = 20;
const c = 30;

function myFunction() {
    var x = 100;
    let y = 200;
    const z = 300;

    console.log("Inside Function:");
    console.log(x);
    console.log(y);
    console.log(z);
}

myFunction();

if (true) {
    var p = 40;
    let q = 50;
    const r = 60;

    console.log("Inside Block:");
    console.log(p);
    console.log(q);
    console.log(r);
}

console.log("Outside Block:");

console.log(p); // Accessible
console.log(q); // Error
console.log(r); // Error