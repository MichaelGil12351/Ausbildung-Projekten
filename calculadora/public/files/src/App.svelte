<script>
    import {onMount} from "svelte";
    import {musicList} from "./musiclist.js";

    let currentSongIndex = 0;
    let playerState = "play";
    let audioElement;
    let mainElement;

    function prev(){
        if(currentSongIndex == 0) {
            currentSongIndex= $musicList.length - 1;
        }
        else{
            currentSongIndex = (currentSongIndex -1) % $musicList.length;
        }
        playerState ="play"
    }
    function playpause(){
        if(playerState == "play"){
            playerState = "pause";
            audioElement.pause();
        }
        else{
            playerState = "play";
            audioElement.play();
        }
    }

    function next(){
        currentSongIndex = (currentSongIndex + 1) % $musicList.length;
    }
    function setSong(i){
        currentSongIndex = 1;
        playerState = "play;"
    }
</script>

<style>
    main {
            position:  fixed;
            top : 0px;
            left: 0px;
            width: 100%;
            height: 100%;
        }
    audio {
            display: none;
        }
    .player {
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
        width: 380px;
        height: 480px;
        display: flex;
        flex-direction: colum;
        border-radius: 20px;
        overflow: hidden;

       
    }
    .player .current-song{
            height: 120px;
            padding: 10px;
            display: flex;
            background: rgba(255,255,255,0.8);
            z-index: 2;
        }
        .player .current-song .avatar{
            width: 100px;
            height: 100px;
            padding: 10px;
            text-align: center;
        }
        .player .current-song .avatar img{
            width: 100%;
            height: 100%;
            border-radius: 50%;
            object-fit: cover;
        }
        .player .current-song .song-controls{
            
        }
</style>

<main bind:this ={mainElement}>
    <audio>
        src ={"./files/audio/"+$musicList[currentSongIndex].audio}
        bind:this={audioElement};
        autoplay="false";
    </audio>
    <div class="player">
        <div class="current-song">
            <div class="avatar">
                <!-- svelte-ignore a11y-missing-attribute -->
                <img src={$musicList[currentSongIndex].image}>
            </div>
            <div class="song-controls">
                <h2>{$musicList[currentSongIndex].name}</h2>
                <div class="controls">
                    <button on:click={prev}>
                       <i class="fa fa-backward"></i>     
                    </button>
                    <button on:click={playpause}>
                        {#if playerState == "play"}
                            <i class="fa fa-pause"></i>
                        {:else}
                            <i class="fa fa-play"></i>
                        {/if}
                    </button>
                    <button on:click={next}>
                        <i class="fa fa-forward"></i>
                    </button>
                </div>
            </div>
        </div>
        <div class="song-list">
            {#each  $musicList as music, i }
                <div
                    class="{i==currentSongIndex ? "active" : ""}"
                    on:click="{() => setSong(i)}"
                 >
                 <div class="avatar">
                    <img src={music.image}>
                 </div>
                 <div class="song-details">
                    <h2>{music.name}</h2>
                    <p>{music.artist}</p>
                 </div>
                </div>
            {/each}
        </div>
    </div>
</main>