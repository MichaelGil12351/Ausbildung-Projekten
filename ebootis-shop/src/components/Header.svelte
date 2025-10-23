<script>
    export let y;

export let tabs = [
    { name: "ERP-Software", link: "#software" },
    { name: "Services", link: "#services" },
    { name: "Ratgeber", link: "#ratgeber" },
    { name: "Referenzen", link: "#referenzen" },
    { name: "Über uns", link: "#uberuns" },
    { name: "Kontakt", link: "#kontakt" },
    { name: "Shop", link: "#kontakt" },
];
</script>

<header class="flex items-center  bg-yellow text-blue-700 pl-6">

<a class="navbar-brand" href="https://www.ebootis.de/">
    <img src="img/ebootisLoge.png" alt="Ebootis Logo" class="h-16 object-contain">
</a>

<nav class="flex gap-7 ml-4">
    {#each tabs as tab, index}
        <a href={tab.link}
            class="text-lg font-medium hover:text-red-400 transition duration-100"
        >
            {tab.name}
        </a>
    {/each}
</nav>
</header>
