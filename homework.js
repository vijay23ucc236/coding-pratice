// let arr = [10, 20, 30, 40, 50];

// let sum = 0;

// for (let i = 0; i < arr.length; i++) {
//     sum = sum + arr[i];
// }

// console.log("Sum of Array:", sum);



// let arr = [10, 15, 20, 25, 30, 35];

// let even = 0;
// let odd = 0;

// for (let i = 0; i < arr.length; i++) {

//     if (arr[i] % 2 == 0) {
//         even++;
//     } else {
//         odd++;
//     }
// }

// console.log("Even Count:", even);
// console.log("Odd Count:", odd);

let arr = [10, 20, 30, 40, 50];

let reverse = [];

for (let i = arr.length - 1; i >= 0; i--) {
    reverse.push(arr[i]);
}

console.log("Reversed Array:", reverse);
