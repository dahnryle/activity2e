<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/bootstrap.css">
    <title>Daninextdoor</title>
</head>
<body>
    <div class="container mt-5">
    <div class="row justify-content-center">
      <div class="col-md-4"> <!-- Small width -->
        <div class="card shadow-sm rounded-4">
          <div class="card-header bg-primary text-white text-center">
            <h5>Enter Four Numbers</h5>
          </div>
          <div class="card-body">
            <form method="post" action="PROCESS.PHP">
              <div class="mb-3">
                <label for="firstNumber" class="form-label">First Number</label>
                <input type="number" class="form-control" id="firstNumber" placeholder="First number"name="num1">
              </div>

              <div class="mb-3">
                <label for="secondNumber" class="form-label">Second Number</label>
                <input type="number" class="form-control" id="secondNumber" placeholder="Second number"name="num2">
              </div>

              <div class="mb-3">
                <label for="thirdNumber" class="form-label">Third Number</label>
                <input type="number" class="form-control" id="thirdNumber" placeholder="Third number"name="num3">
              </div>

              <div class="mb-3">
                <label for="fourthNumber" class="form-label">Fourth Number</label>
                <input type="number" class="form-control" id="fourthNumber" placeholder="Fourth number"name="num4">
              </div>

              <button type="submit" class="btn btn-success w-100">Submit</button>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>

</body>
</html>