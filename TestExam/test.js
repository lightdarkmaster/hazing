const numbers = [12,13,34,3,1,58,2,5,5];

// console.log(numbers[1]);

const getDuplicateNumbers =(arr)=>{
    const arrLength = arr.length;
    for(i=0; i <=arrLength; i++){
        
    }
    return i;
}


const fib=(arr)=>{
    const n = arr.length;
    for(i=0; i < n -1; i++){
        for(j = 0; j < n -i - 1; j++){
            if(arr[j] > arr[j + 1]){
                var temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

// console.log(getDuplicateNumbers(numbers));
console.log(fib(numbers));