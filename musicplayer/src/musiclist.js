import { writable} from "svelte/store";

export const musicList = writable([
    {
        image: "alexander.jpg",
        audio: "alexander.mp3",
        name: "Que sorpresa",
        artist: "Alexander Abreu"
    },
    {
        image: "isaac.jpg",
        audio: "isaac.mp3",
        name: "Necesito una amiga",
        artist: "Isaac delgado"
    },
    {
        image: "ferxo.jpg",
        audio: "ferxo.mp3",
        name: "Normal",
        artist: "Ferxo"
    },
    {
        image: "ruben.jpg",
        audio: "ruben.mp3",
        name: "Decisiones",
        artist: "Ruben Blades"
    },
    {

        image: "arcangel.jpg",
        audio: "arcangel.mp3",
        name: "JS4E",
        artist: "Arcangel"
    }
]);