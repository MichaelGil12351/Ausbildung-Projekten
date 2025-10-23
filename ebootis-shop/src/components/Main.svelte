<script>
    let cart = [];
    $: total = cart.reduce((sum, item) => sum + item.price * item.quantity, 0);
    let products = [
      {
        id: 1,
        name: "Laptop",
        image:
          "https://encrypted-tbn2.gstatic.com/shopping?q=tbn:ANd9GcRQRyN04wWb0aVLYjb7L6E4PZvMykhwHew856wMXb94kRaKkYVNUQ0-9oQpEcjDlCP3cbGNdblgEWCADI7Dxt6dxTjP7qx2s427S2NDka-fEqo52yJ6OPar7A",
        price: 499,
        quantity: 1
      },
      {
        id: 2,
        name: "Iphone",
        image:
          "https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcSdEF5QJmNLoxOkYc8ikIBu_vJaR90pDso-5nYvGuGLR5-tyuWVEnRUw5Yz70dNdR5k4cCCwGjYE0XwPSB--jLd2JGzBw-Oc9T6cKuA5fQbYkZG3YvmOHIkpUQ",
        price: 650,
        quantity: 1
      },
      {
        id: 3,
        name: "Samsung",
        image:
          "https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcSNtyeIps8q2SJBqm0F6yMjEAsasjOo_w__w6mheqXY30L_zJGpVjaWgdxMIfWq4G6DGXCNc-2kBR6LZDEAeRgxPDIfM6ESisbT6pAHHyGmMOtxq7wIYFghbf8",
        price: 329,
        quantity: 1
      },
      {
        id: 4,
        name: "Tablet",
        image:
          "https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcRutv1zSVW-g3N5meXuCKyJXM6TdBGsxvp0_cBf9ko1r9cJowG0pc5cTH14vz0gGvPhl2husxZsFXO9uk4jcUnThqiZMikMhWruvm4ekxIOuITutnV_3hBQ",
        price: 500,
        quantity: 1
      },
      {
        id: 5,
        name: "PS5",
        image:
          "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcTsbKuU8wk8BDi_zVQtv_uOmA1recKtNu3L7-kFzls45u6w5XUs7rTdgY7BIetYQZdN_PAyGVsTeOfv6WiOwwN00edeigSC6BuDhe3yFIaeZJupBT8lyS2oMg",
        price: 250,
        quantity: 1
      },
      {
        id: 6,
        name: "FC25",
        image:
          "https://preview.redd.it/fc25-standard-edition-cover-released-v0-yikie8k8y2dd1.jpeg?width=1080&crop=smart&auto=webp&s=3479ecce3f6ec8f77bf849930709ac692d09e669",
        price: 50,
        quantity: 1
      },
      {
        id: 7,
        name: "Chocolate",
        image:
          "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cd/Green_and_Black%27s_dark_chocolate_bar_2.jpg/640px-Green_and_Black%27s_dark_chocolate_bar_2.jpg",
        price: 20,
        quantity: 1
      },
      {
        id: 8,
        name: "Airpods",
        image:
          "https://bsimg.nl/images/apple-airpods-pro-2-usb-c_1.png/zy8yGz4b8LcHYGJ3avJkIDG6nhE%3D/fit-in/365x365/filters%3Aformat%28png%29%3Aupscale%28%29",
        price: 250,
        quantity: 1
      },
      {
        id: 9,
        name: "Haus",
        image:
          "https://na.rdcpix.com/441543283/7d78c3da924dfcf1977b78023284c969w-c0xd-w640_h480_q80.jpg",
        price: 55450,
        quantity: 1
      },
      {
        id: 10,
        name: "Moto",
        image:
          "https://images5.1000ps.net/images_bikekat/2024/28-Moto_Guzzi/11894-V9_Bobber_Special_Edition/001-638412674585171585-moto-guzzi-v9-bobber-special-edition.jpg?width=480&height=360&mode=crop",
        price: 1250,
        quantity: 1
      },
      {
        id: 11,
        name: "Mercedes",
        image:
          "https://www.merbag.de/media/5njp2gro/amg_gle_suv.jpg?mode=pad&quality=100&width=1032&preferFocalPoint=false&useCropDimensions=false&maxwidth=3840&maxheight=3840&format=webp&lazyload=true&lazyloadPixelated=true&c.focalPoint=0.5,0.5&c.finalmode=crop&c.zoom=false",
        price: 23350,
        quantity: 1
      },
      {
        id: 12,
        name: "Binoculars",
        image:
         "https://m.media-amazon.com/images/I/71jdftazCFL._AC_UF894,1000_QL80_.jpg",
        price: 3250,
        quantity: 1
      },
      {
        id: 13,
        name: "IDK",
        image:
          "https://media0.faz.net/ppmedia/w1240/aktuell/1198874907/1.6152306/16x9/wir-wissen-nicht-wem-sie.jpg",
        price: 1250,
        quantity: 1
      }
    ];
  
    const addToCart = (product) => {
      for (let item of cart) {
        if (item.id === product.id) {
          item.quantity += 1;
          cart = cart;
          return;
        }
      }
      cart = [...cart, { ...product, quantity: 1 }];
    };
  
    const minusItem = (product) => {
      for (let item of cart) {
        if (item.id === product.id) {
          if (product.quantity > 1) {
            item.quantity -= 1;
          } else {
            cart = cart.filter((cartItem) => cartItem !== product);
          }
          cart = [...cart];
          return;
        }
      }
    };
  
    const plusItem = (product) => {
      for (let item of cart) {
        if (item.id === product.id) {
          item.quantity += 1;
          cart = [...cart];
          return;
        }
      }
    };
  </script>
  
  <div class="layout">
    <!-- Products section -->
    <div class="product-section">
      <p class="p-4 text-lg font-semibold">Available Products</p>
      <div class="grid grid-cols-3 gap-6">
        {#each products as product}
          <div class="bg-white p-4 rounded-lg shadow-md">
            <div
              class="h-32 w-32 mx-auto bg-center bg-no-repeat bg-contain"
              style="background-image: url({product.image})"
            ></div>
            <h4 class="text-lg font-semibold text-center mt-4">{product.name}</h4>
            <p class="text-center text-gray-600">{product.price}€</p>
            <button
              on:click={() => addToCart(product)}
              class="block bg-blue-600 hover:bg-blue-700 text-white text-sm font-medium py-2 px-4 rounded mt-4 mx-auto"
            >
              Add to cart
            </button>
          </div>
        {/each}
      </div>
    </div>
  
    <!-- Cart section -->
    <div class="cart-section">
      <p class="p-4 text-lg font-semibold">Your Cart</p>
      <div class="cart-list p-4 bg-gray-100 rounded-md shadow-md">
        {#each cart as item}
          <div class="flex items-center justify-between bg-white p-4 rounded-md shadow mb-4">
            <div class="flex items-center gap-4">
              <img src={item.image} alt={item.name} class="h-16 w-16 object-cover rounded" />
              <div>
                <h4 class="text-lg font-semibold">{item.name}</h4>
                <p class="text-sm text-gray-600">{item.price}€ each</p>
              </div>
            </div>
            <div class="flex items-center gap-2">
              <button
                on:click={() => minusItem(item)}
                class="bg-blue-100 hover:bg-blue-300 text-white rounded-full w-8 h-8 flex items-center justify-center"
              >
                -
              </button>
              <span class="text-lg font-medium">{item.quantity}</span>
              <button
                on:click={() => plusItem(item)}
                class="bg-blue-300 hover:bg-blue-900 text-white rounded-full w-8 h-8 flex items-center justify-center"
              >
                +
              </button>
            </div>
            <p class="text-lg font-semibold">{item.price * item.quantity}€</p>
          </div>
        {/each}
        <div class="total text-right mt-4">
          <h4 class="text-2xl font-bold">Total: {total}€</h4>
        </div>
      </div>
    </div>
  </div>

  <style>
    .layout {
      display: grid;
      grid-template-columns: 2fr 1fr;
      gap: 24px;
      padding: 16px;
    }
  
    .product-section {
      background-color: #f9f9f9;
      padding: 16px;
      border-radius: 8px;
    }
  
    .cart-section {
      background-color: #fff;
      border: 1px solid #e5e7eb;
      padding: 16px;
      border-radius: 8px;
      box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    }
  </style>