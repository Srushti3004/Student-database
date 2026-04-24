let products = [];

function getNextId() {
  
  let id = 1;
  while (products.some(p => p.id === id)) {
    id++;
  }
  return id;
}

function addProduct() {
  const name = document.getElementById("name").value.trim();
  const price = parseFloat(document.getElementById("price").value);
  const qty = parseInt(document.getElementById("qty").value);

  if (!name || isNaN(price) || isNaN(qty)) {
    alert("Please enter valid details!");
    return;
  }

  const id = getNextId(); // ✅ dynamic ID assignment
  products.push({ id, name, price, qty });
  clearInputs();
  renderTable();
}

function clearInputs() {
  document.getElementById("name").value = "";
  document.getElementById("price").value = "";
  document.getElementById("qty").value = "";
}

function renderTable() {
  const tbody = document.querySelector("#productTable tbody");
  tbody.innerHTML = "";

  products.forEach((p) => {
    const row = `<tr>
      <td>${p.id}</td>
      <td>${p.name}</td>
      <td>${p.price}</td>
      <td>${p.qty}</td>
      <td>
        <button onclick="editProduct(${p.id})">Edit</button>
        <button onclick="deleteProduct(${p.id})">Delete</button>
      </td>
    </tr>`;
    tbody.innerHTML += row;
  });
}

function editProduct(id) {
  const p = products.find((x) => x.id === id);
  const newName = prompt("Enter new name:", p.name);
  const newPrice = prompt("Enter new price:", p.price);
  const newQty = prompt("Enter new quantity:", p.qty);

  if (newName && newPrice && newQty) {
    p.name = newName;
    p.price = parseFloat(newPrice);
    p.qty = parseInt(newQty);
    renderTable();
  }
}

function deleteProduct(id) {
  products = products.filter((p) => p.id !== id);
  renderTable();
}

function searchProduct() {
  const query = document.getElementById("search").value.toLowerCase();
  const rows = document.querySelectorAll("#productTable tbody tr");

  rows.forEach(row => {
    const name = row.cells[1].textContent.toLowerCase();
    if (name.includes(query)) row.style.display = "";
    else row.style.display = "none";
  });
}