<script>
    let total = 0;
    let console = "";
    let state = null;
    let mainElement;

    function resolveState() {
        switch (state) {
            case "add":
                total += parseFloat(console);
                console = "0";
                break;
            case "substract":
                total -= parseFloat(console);
                console = "0";
                break;
            case "multiply":
                total *= parseFloat(console);
                console = "0";
                break;
            case "division":
                total /= parseFloat(console);
                console = "0";
                break;
            default:
                total = parseFloat(console);
                console = "0";
                break;
        }
    }
    function setOperation(operation) {
        resolveState();
        state = operation;
    }
    function setValue(value) {
        if (console.toString() == "0" || state == "equal") {
            console = "";
        }
        if (state == "equal") {
            state = null;
        }
        if (value == "C") {
            total = 0;
            state = null;
            console = "";
            return;
        }
        console = console + value;
    }

    function equal() {
        resolveState();
        console = total.toString();
        state = "equal";
    }
</script>

<main bind:this={mainElement}>
    <div class="calculator">
        <input type="text" bind:value={console} readonly />
        <div class="buttons">
            <div class="numbers">
                <div class="row">
                    <button on:click={() => setValue("7")}>7</button>
                    <button on:click={() => setValue("8")}>8</button>
                    <button on:click={() => setValue("9")}>9</button>
                </div>
                <div class="row">
                    <button on:click={() => setValue("4")}>4</button>
                    <button on:click={() => setValue("5")}>5</button>
                    <button on:click={() => setValue("6")}>6</button>
                </div>
                <div class="row">
                    <button on:click={() => setValue("1")}>1</button>
                    <button on:click={() => setValue("2")}>2</button>
                    <button on:click={() => setValue("3")}>3</button>
                </div>
                <div class="row">
                    <button on:click={() => setValue("0")}>0</button>
                    <button on:click={() => setValue(".")}>.</button>
                    <button on:click={() => setValue("C")}>C</button>
                    <div class="equals">
                        <button class="equal" on:click={equal}>=</button>
                    </div>
                </div>
            </div>

            <div class="operations">
                <button class="operator" on:click={() => setOperation("add")}
                    >+</button
                >
                <button
                    class="operator"
                    on:click={() => setOperation("substract")}>-</button
                >
                <button
                    class="operator"
                    on:click={() => setOperation("multiply")}>*</button
                >
                <button class="operator" on:click={() => setOperation("divide")}
                    >/</button
                >
            </div>
        </div>
    </div>
</main>

<style>
    main {
        position: fixed;
        background-color: #16a085;
        top: 0px;
        left: 0px;
        width: 100%;
        width: 100%;
        height: 100%;
    }

    .equals button {
        margin-left: 5%;
        margin-top: 5%;
        width: 160px;
        text-align: center;
        background-color: #f39c12 !important;

        border-radius: 50px;
    }
    .calculator {
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
        width: 250px;
        background-color: #2c3e50;
        border-radius: 15px;
        padding: 20px;
        box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.3);
    }

    input {
        width: 100%;
        font-size: 24px;
        text-align: right;
        background-color: #34495e;
        color: white;
        border: 2px solid #1abc9c;
        border-radius: 12px;
        margin-bottom: 20px;
        outline: none;
    }

    .buttons {
        display: flex;
        gap: 10px;
    }

    .numbers {
        grid-column: span 3;
        display: grid;

        gap: 10px;
    }

    .operations {
        grid-column: span 1;
        display: flex;
        flex-direction: column;
        gap: 10px;
    }

    .buttons button {
        padding: 20px;
        font-size: 20px;
        color: white;
        background: #34495e;
        border: none;
        border-radius: 10px;
        cursor: pointer;
        transition: background 0.9s;
    }

    .buttons button:hover {
        background: #1abc9c;
    }

    .operations .operator {
        background-color: #f39c12;
    }

    .operations .operator:hover {
        background-color: #e67e22;
    }

    .equal:hover {
        background-color: #16a085;
    }
</style>
