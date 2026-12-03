const number = 10;
const guessNumber = 10;

if(guessNumber < number){
    console.log("Number is Low ");
}else if(guessNumber > number){
    console.log("Number too high")
}else{
    console.log("You got it!")
}

numbersOfGuess = [12,43,34,6,43,2];

if(numbersOfGuess)

console.log(numbersOfGuess.length);


function getRandomNumber(min, max){
    return Math.floor(Math.random() * (max - min + 1)) + min;
}

function squareNumber(num){
    return num * num;
}

function unknownFunction(){
    const randomNum = getRandomNumber(1, 100);
    const squaredNum = squareNumber(randomNum);
    console.log(`Random Number: ${randomNum}, Squared: ${squaredNum}`);

    for(let i = 0; i < 5; i++){
        const randomNum = getRandomNumber(1, 100);
        const squaredNum = squareNumber(randomNum);
        console.log(`Random Number: ${randomNum}, Squared: ${squaredNum}`);
    }
    if(squaredNum > 50){
        console.log("Squared number is greater than 50");
    }
    
}

function getRandomNumber(min, max){
    return Math.floor(Math.random() * (max - min + 1)) + min;
}

getRandomNumber(1, 100);
console.log(getRandomNumber(1, 100));
