let cart = [];
function addToCart(product, price) {
  cart.push({ product, price });
  document.getElementById("cart").innerText = `Cart (20${cart.length})`;
  console.log(cart);
}
