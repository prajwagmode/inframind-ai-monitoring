from fastapi import FastAPI
from pydantic import BaseModel
import numpy as np
from sklearn.ensemble import IsolationForest

app = FastAPI()

# 🔥 Train model on normal server behavior
normal_data = np.array([
    [30, 40, 50],
    [35, 45, 55],
    [32, 42, 52],
    [28, 38, 48],
    [33, 43, 53],
    [31, 41, 51]
])

model = IsolationForest(contamination=0.1)
model.fit(normal_data)


class MetricRequest(BaseModel):
    cpu: float
    memory: float
    disk: float


@app.post("/predict")
def predict(metric: MetricRequest):
    data = np.array([[metric.cpu, metric.memory, metric.disk]])

    score = model.decision_function(data)[0]
    prediction = model.predict(data)[0]  # -1 = anomaly, 1 = normal

    return {
        "anomalyScore": float(score),
        "isAnomaly": True if prediction == -1 else False
    }
