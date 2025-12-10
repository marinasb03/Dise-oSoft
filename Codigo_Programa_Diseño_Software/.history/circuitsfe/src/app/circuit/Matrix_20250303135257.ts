export class Matrix{
    values : number[][]
    constructor(inputQubits : number, outputQubits : number){     
        this.values = []
        let rows = Math.pow(2, inputQubits)
        let cols = Math.pow(2, outputQubits)
        for(let i = 0; i < Math.pow(2, inputQubits); i++){
            this.values[i] = []
            for(let j = 0; j < Math.pow(2, outputQubits); j++){
                this.values[i][j] = 0
            }
        }
    }
}
