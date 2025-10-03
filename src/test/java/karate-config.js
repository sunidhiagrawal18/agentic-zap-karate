function fn() {
  var config = {
    baseUrl: 'http://localhost:3000'
  };
  
  karate.configure('connectTimeout', 30000);
  karate.configure('readTimeout', 30000);
  
  return config;
}
