const name = "Chan";

for(letters of name){
    // console.log(letters);
}

if(name.length > 0){
    console.log("True");
}else{
    console.log("False");
}


const arr = [1, 2, 3, 4, 5];
console.log(arr.length);

function getMaxProduct(arr){
    const max = Math.max(...arr);
    const min = Math.min(...arr);
    const product = max * min;
    return product;
}
const testObject = {
    "Name": "Chan",
    "Age": 25,
    "Address": "123 Main St",
    "Weight": 70
};


const anotherObject = {
    "Name": "Chan",
    "Age": 25,
    "Address": "123 Main St",
    "Weight": 70,
    "favoriteColor": [
        "red",
        "blue",
        "green"
    ]
};






console.log((testObject))
// console.log(testObject.Name);
// console.log(getMaxProduct(arr));
